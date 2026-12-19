package awa.botbotserver.reimumoney.bank;

import awa.botbotserver.reimumoney.MoneyMod;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.LongArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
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
                                .then(change(CoinType.GOLD, true))
                                .then(change(CoinType.COPPER, true))
                                .then(change(CoinType.IRON, true))
                                .then(change(CoinType.ALUMINUM, true))))
                .then(Commands.literal("remove")
                        .then(Commands.argument("player", EntityArgument.player())
                                .then(change(CoinType.GOLD, false))
                                .then(change(CoinType.COPPER, false))
                                .then(change(CoinType.IRON, false))
                                .then(change(CoinType.ALUMINUM, false)))));
    }

    private static LiteralArgumentBuilder<CommandSourceStack> change(CoinType type, boolean increase) {
        return Commands.literal(type.id())
                .then(Commands.argument("amount", LongArgumentType.longArg(1L))
                        .executes(context -> apply(context, type, increase)));
    }

    private static int apply(CommandContext<CommandSourceStack> context, CoinType type, boolean increase) throws CommandSyntaxException {
        ServerPlayer target = EntityArgument.getPlayer(context, "player");
        long amount = LongArgumentType.getLong(context, "amount");
        BankAccountData accounts = BankAccountData.get(target.level());
        Component coinName = Component.translatable("gui.rumemoney." + type.id());
        boolean changed = increase
                ? accounts.credit(target.getUUID(), type, amount)
                : accounts.debit(target.getUUID(), type, amount);
        if (!changed) {
            if (increase) {
                context.getSource().sendFailure(Component.translatable(
                        "commands.rumemoney.overflow", target.getDisplayName(), coinName));
            } else {
                long balance = accounts.balanceOf(target.getUUID(), type);
                context.getSource().sendFailure(Component.translatable(
                        "commands.rumemoney.remove.insufficient",
                        target.getDisplayName(), coinName, Currency.format(amount), Currency.format(balance)));
            }
            return 0;
        }
        long balance = accounts.balanceOf(target.getUUID(), type);
        String key = increase ? "commands.rumemoney.add.success" : "commands.rumemoney.remove.success";
        context.getSource().sendSuccess(() -> Component.translatable(
                key, target.getDisplayName(), Currency.format(amount), coinName, Currency.format(balance)), false);
        return 1;
    }
}
