package com.example.money;

import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.bus.api.IEventBus;

public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MoneyMod.MOD_ID);

    public static final DeferredItem<Item> REIMU_COIN = ITEMS.registerSimpleItem(
            "reimu_coin",
            new Item.Properties().stacksTo(64)
    );

    private ModItems() {
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}