package awa.botbotserver.reimumoney;

import awa.botbotserver.reimumoney.bank.BankMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public final class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, MoneyMod.MOD_ID);

    public static final Supplier<MenuType<BankMenu>> BANK = MENUS.register(
            "bank",
            () -> new MenuType<>(BankMenu::new, FeatureFlags.VANILLA_SET)
    );

    private ModMenus() {
    }

    public static void register(IEventBus eventBus) {
        MENUS.register(eventBus);
    }
}
