package awa.botbotserver.reimumoney.sword;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.ItemLore;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MuCoinSwordItem extends Item {

    private static final String KILLS_KEY = "kills";
    private static final String INIT_KEY = "initialized";
    /** Shared between the item registration durability and getMaxDamage; keep them in sync. */
    public static final int MAX_DURABILITY = 8989; // 设计彩蛋 非原版耐久
    private static final double DAMAGE_TIER1 = 8.9;
    private static final double DAMAGE_TIER2 = 18.9;
    private static final double DAMAGE_TIER3 = 89.0;
    private static final int KILLS_TIER2 = 100;
    private static final int KILLS_TIER3 = 1000;
    private static final double ATTACK_SPEED = -2.4;
    private static final int ENCH_LOOTING_LEVEL = 3; // 原版掠夺上限
    private static final int ENCH_FIRE_ASPECT_LEVEL = 2; // 原版火焰附加上限
    private static final int ENCH_UNBREAKING_LEVEL = 10; // 设计值 原版耐久上限 3
    private static final int ENCH_SWEEPING_EDGE_LEVEL = 8; // 设计值 原版横扫之刃上限 3
    private static final int NAME_COLOR = 0xFF0000; // 纯红 名字颜色
    private static final int LORE_COLOR = 0xFF6B6B; // 淡红 lore 颜色

    public MuCoinSwordItem(Properties properties) {
        super(properties);
    }

    @Override
    public Component getName(ItemStack stack) {
        return Component.translatable(getDescriptionId(stack)).withStyle(style -> style.withColor(NAME_COLOR));
    }

    private static ItemAttributeModifiers attributeModifiers(double damage) {
        return ItemAttributeModifiers.builder()
                .add(Attributes.ATTACK_DAMAGE,
                        new AttributeModifier(BASE_ATTACK_DAMAGE_ID, damage, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .add(Attributes.ATTACK_SPEED,
                        new AttributeModifier(BASE_ATTACK_SPEED_ID, ATTACK_SPEED, AttributeModifier.Operation.ADD_VALUE),
                        EquipmentSlotGroup.MAINHAND)
                .build();
    }

    public static ItemAttributeModifiers createAttributes() {
        return attributeModifiers(DAMAGE_TIER1);
    }

    @Override
    public void inventoryTick(ItemStack stack, net.minecraft.world.level.Level level, net.minecraft.world.entity.Entity entity, int slotId, boolean isSelected) {
        if (!level.isClientSide()) {
            ensureInitialized(stack, level.registryAccess());
        }
    }

    private static void ensureInitialized(ItemStack stack, HolderLookup.Provider registries) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data != null && data.copyTag().contains(INIT_KEY, CompoundTag.TAG_BYTE)) {
            // Components were written once at registration; updating them on every
            // server tick only churned the item's data for no benefit.
            return;
        }
        ItemEnchantments enchantments = stack.get(DataComponents.ENCHANTMENTS);
        if (enchantments == null || enchantments.isEmpty()) {
            applyDefaultEnchantments(stack, registries);
        }
        if (!stack.has(DataComponents.CUSTOM_DATA)) {
            setKills(stack, 0);
        } else {
            updateAttributes(stack);
        }
        updateLore(stack);
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putByte(INIT_KEY, (byte) 1));
    }

    @Override
    public boolean isEnchantable(ItemStack stack) {
        return false;
    }

    @Override
    public boolean isDamageable(ItemStack stack) {
        return true;
    }

    @Override
    public int getMaxDamage(ItemStack stack) {
        return MAX_DURABILITY;
    }

    @Override
    public boolean hurtEnemy(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        stack.hurtAndBreak(1, attacker, EquipmentSlot.MAINHAND);
        return true;
    }

    public static int getKills(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return 0;
        CompoundTag tag = data.copyTag();
        return tag.contains(KILLS_KEY, CompoundTag.TAG_INT) ? tag.getInt(KILLS_KEY) : 0;
    }

    public static void setKills(ItemStack stack, int kills) {
        CustomData.update(DataComponents.CUSTOM_DATA, stack, tag -> tag.putInt(KILLS_KEY, kills));
        updateAttributes(stack);
        updateLore(stack);
    }

    public static void updateAttributes(ItemStack stack) {
        stack.set(DataComponents.ATTRIBUTE_MODIFIERS,
                attributeModifiers(getDamageForTier(getTier(getKills(stack)))));
    }

    public static int getTier(int kills) {
        if (kills >= KILLS_TIER3) return 3;
        if (kills >= KILLS_TIER2) return 2;
        return 1;
    }

    public static double getDamageForTier(int tier) {
        return switch (tier) {
            case 1 -> DAMAGE_TIER1;
            case 2 -> DAMAGE_TIER2;
            case 3 -> DAMAGE_TIER3;
            default -> DAMAGE_TIER1;
        };
    }

    private static Holder<Enchantment> lookupEnchantment(HolderLookup.Provider registries, ResourceKey<Enchantment> key) {
        return registries.lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(key);
    }

    public static void applyDefaultEnchantments(ItemStack stack, HolderLookup.Provider registries) {
        ItemEnchantments.Mutable mutable = new ItemEnchantments.Mutable(ItemEnchantments.EMPTY);
        mutable.set(lookupEnchantment(registries, Enchantments.LOOTING), ENCH_LOOTING_LEVEL);
        mutable.set(lookupEnchantment(registries, Enchantments.FIRE_ASPECT), ENCH_FIRE_ASPECT_LEVEL);
        mutable.set(lookupEnchantment(registries, Enchantments.UNBREAKING), ENCH_UNBREAKING_LEVEL);
        mutable.set(lookupEnchantment(registries, Enchantments.SWEEPING_EDGE), ENCH_SWEEPING_EDGE_LEVEL);
        stack.set(DataComponents.ENCHANTMENTS, mutable.toImmutable());
    }

    public static void updateLore(ItemStack stack) {
        int kills = getKills(stack);
        int tier = getTier(kills);

        List<Component> loreLines = new ArrayList<>();

        String stageKey = switch (tier) {
            case 1 -> "item.rumemoney.mu_coin_sword.stage1";
            case 2 -> "item.rumemoney.mu_coin_sword.stage2";
            case 3 -> "item.rumemoney.mu_coin_sword.stage3";
            default -> "item.rumemoney.mu_coin_sword.stage1";
        };

        loreLines.add(Component.translatable(
                "item.rumemoney.mu_coin_sword.stage",
                Component.translatable(stageKey),
                String.format(Locale.ROOT, "%.1f", getDamageForTier(tier)),
                kills
        ).withStyle(style -> style.withColor(LORE_COLOR).withItalic(false)));

        loreLines.add(Component.empty());
        loreLines.add(Component.translatable("item.rumemoney.mu_coin_sword.lore1").withStyle(style -> style.withColor(LORE_COLOR).withItalic(false)));
        loreLines.add(Component.translatable("item.rumemoney.mu_coin_sword.lore2").withStyle(style -> style.withColor(LORE_COLOR).withItalic(false)));
        loreLines.add(Component.translatable("item.rumemoney.mu_coin_sword.lore3").withStyle(style -> style.withColor(LORE_COLOR).withItalic(false)));

        stack.set(DataComponents.LORE, new ItemLore(loreLines));
    }
}
