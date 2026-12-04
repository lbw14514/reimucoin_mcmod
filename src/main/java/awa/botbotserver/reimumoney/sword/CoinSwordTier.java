package awa.botbotserver.reimumoney.sword;

/**
 * 分档纯逻辑 不引用 Minecraft 类 单测直接打这里
 * 5 个分档常量均为设计值 参照 README 功能列表的成长型神剑说明 非原版数值
 */
public final class CoinSwordTier {

    private static final double DAMAGE_TIER1 = 8.9; // 设计值 初始伤害
    private static final double DAMAGE_TIER2 = 18.9; // 设计值 100 击杀伤害
    private static final double DAMAGE_TIER3 = 89.0; // 设计值 1000 击杀伤害
    private static final int KILLS_TIER2 = 100; // 设计值 二档门槛
    private static final int KILLS_TIER3 = 1000; // 设计值 三档门槛

    private CoinSwordTier() {
    }

    public static int tier(int kills) {
        if (kills >= KILLS_TIER3) return 3;
        if (kills >= KILLS_TIER2) return 2;
        return 1;
    }

    public static double damageForTier(int tier) {
        return switch (tier) {
            case 1 -> DAMAGE_TIER1;
            case 2 -> DAMAGE_TIER2;
            case 3 -> DAMAGE_TIER3;
            default -> DAMAGE_TIER1; // 未知档按一档兜底
        };
    }
}
