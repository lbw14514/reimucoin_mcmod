package awa.botbotserver.reimumoney;

import awa.botbotserver.reimumoney.sword.MuCoinSwordItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.bus.api.IEventBus;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoneyMod.MOD_ID);

    public static final DeferredItem<Item> REIMU_COIN = ITEMS.registerSimpleItem(
            "reimu_coin",
            new Item.Properties().stacksTo(64) // 原版默认最大堆叠
    );

    public static final DeferredItem<Item> MU_COIN_SWORD = ITEMS.registerItem(
            "mu_coin_sword",
            props -> new MuCoinSwordItem(props),
            new Item.Properties()
                    .stacksTo(1)
                    .durability(MuCoinSwordItem.MAX_DURABILITY)
                    .attributes(MuCoinSwordItem.createAttributes())
    );

    public static final DeferredItem<Item> ENCHANTED_REIMU = ITEMS.registerItem(
            "enchanted_reimu",
            props -> new EnchantedReimuItem(props),
            new Item.Properties()
    );

    private ModItems() {
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
