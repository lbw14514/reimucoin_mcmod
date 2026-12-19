package awa.botbotserver.reimumoney.bank;

import awa.botbotserver.reimumoney.MoneyMod;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;

@EventBusSubscriber(modid = MoneyMod.MOD_ID)
public final class BankCommands {
    private BankCommands() {
    }

    @SubscribeEvent
    public static void register(RegisterCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        dispatcher.register(Commands.literal("rumemoney")
                .requires(source -> source.permissions().hasPermission(Permissions.COMMANDS_GAMEMASTER))
                .then(Commands.literal("add")
                        .then(Commands.argument("player", EntityArgument.player())
                                .then(Commands.argument("amount", LongArgumentType.longArg(1L))
                                        .executes(BankCommands::add))))
                .then(Commands.literal("remove")
                        .then(Commands.argument("player", EntityArgument.player())
                                .then(Commands.argument("amount", LongArgumentType.longArg(1L))
                                        .executes(BankCommands::remove)))));
    }

    private static int add(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer target = EntityArgument.getPlayer(context, "player");
        long amount = LongArgumentType.getLong(context, "amount");
        BankAccountData accounts = BankAccountData.get(target.level());
        if (!accounts.credit(target.getUUID(), amount)) {
            context.getSource().sendFailure(Component.translatable("commands.rumemoney.overflow"));
            return 0;
        }
        long balance = accounts.balanceOf(target.getUUID());
        context.getSource().sendSuccess(() -> Component.translatable(
                "commands.rumemoney.add.success",
                target.getDisplayName(),
                Currency.format(amount),
                Currency.format(balance)
        ), false);
        return 1;
    }

    private static int remove(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer target = EntityArgument.getPlayer(context, "player");
        long amount = LongArgumentType.getLong(context, "amount");
        BankAccountData accounts = BankAccountData.get(target.level());
        if (!accounts.debit(target.getUUID(), amount)) {
            long balance = accounts.balanceOf(target.getUUID());
            context.getSource().sendFailure(Component.translatable(
                    "commands.rumemoney.remove.insufficient",
                    target.getDisplayName(),
                    Currency.format(amount),
                    Currency.format(balance)
            ));
            return 0;
        }
        long balance = accounts.balanceOf(target.getUUID());
        context.getSource().sendSuccess(() -> Component.translatable(
                "commands.rumemoney.remove.success",
                target.getDisplayName(),
                Currency.format(amount),
                Currency.format(balance)
        ), false);
        return 1;
    }
}
