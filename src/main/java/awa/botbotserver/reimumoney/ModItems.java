package awa.botbotserver.reimumoney;

import awa.botbotserver.reimumoney.bank.BankCardItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.bus.api.IEventBus;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoneyMod.MOD_ID);

    public static final DeferredItem<Item> REIMU_COIN = ITEMS.registerItem(
            "reimu_coin",
            BankCardItem::new,
            properties -> properties.stacksTo(64) // 保留原物品注册名与堆叠上限
    );

    public static final DeferredItem<BlockItem> ATM = ITEMS.registerSimpleBlockItem(ModBlocks.ATM);

    private ModItems() {
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
