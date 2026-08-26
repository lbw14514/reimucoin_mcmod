package awa.botbotserver.reimumoney.sword;

import awa.botbotserver.reimumoney.ModItems;
import awa.botbotserver.reimumoney.MoneyMod;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;

@EventBusSubscriber(modid = MoneyMod.MOD_ID, bus = EventBusSubscriber.Bus.GAME)
public class ModEvents {

    @SubscribeEvent
    public static void onLivingDeath(LivingDeathEvent event) {
        LivingEntity attacker = event.getSource().getEntity() instanceof LivingEntity le ? le : null;
        if (attacker == null) return;

        ItemStack heldItem = attacker.getMainHandItem();
        if (heldItem.getItem() != ModItems.MU_COIN_SWORD.get()) return;

        if (!attacker.level().isClientSide) {
            int kills = MuCoinSwordItem.getKills(heldItem);
            MuCoinSwordItem.setKills(heldItem, kills + 1);
            MuCoinSwordItem.updateLore(heldItem);
        }
    }
}
