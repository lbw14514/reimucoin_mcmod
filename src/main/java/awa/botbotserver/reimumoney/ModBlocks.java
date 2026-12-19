package awa.botbotserver.reimumoney;

import awa.botbotserver.reimumoney.atm.AtmBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MoneyMod.MOD_ID);

    public static final DeferredBlock<AtmBlock> ATM = BLOCKS.registerBlock(
            "atm",
            AtmBlock::new,
            properties -> properties.strength(3.5F).sound(SoundType.METAL)
    );

    private ModBlocks() {
    }

    public static void register(IEventBus eventBus) {
        BLOCKS.register(eventBus);
    }
}
