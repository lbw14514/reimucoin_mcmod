package awa.botbotserver.reimumoney;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(MoneyMod.MOD_ID)
public class MoneyMod {
    public static final String MOD_ID = "rumemoney";

    public MoneyMod(IEventBus modEventBus) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModMenus.register(modEventBus);
    }
}
