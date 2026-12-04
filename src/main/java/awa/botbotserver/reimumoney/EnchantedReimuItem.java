package awa.botbotserver.reimumoney;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class EnchantedReimuItem extends Item {

    private static final int DURATION_TICKS = 89 * 60 * 20; // 设计彩蛋 89 分钟

    private static final FoodProperties FOOD_PROPERTIES = new FoodProperties.Builder()
            .nutrition(8) // 原版牛排的饱食度
            .saturationModifier(1.2F) // 原版金胡萝卜的饱和度修饰
            .effect(new MobEffectInstance(MobEffects.REGENERATION, DURATION_TICKS, 1), 1.0F)
            .effect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, DURATION_TICKS, 0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.FIRE_RESISTANCE, DURATION_TICKS, 0), 1.0F)
            .effect(new MobEffectInstance(MobEffects.ABSORPTION, DURATION_TICKS, 3), 1.0F)
            .alwaysEdible()
            .build();

    public EnchantedReimuItem(Properties properties) {
        super(properties
                .rarity(Rarity.EPIC)
                .food(FOOD_PROPERTIES)
                .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
    }
}
