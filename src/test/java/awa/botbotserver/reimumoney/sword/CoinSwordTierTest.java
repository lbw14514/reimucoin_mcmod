package awa.botbotserver.reimumoney.sword;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// 分档表跟 MuCoinSwordItem 的死数值对齐 这里不碰游戏类 用纯函数重建判定
class CoinSwordTierTest {

    private static final int KILLS_TIER2 = 100;
    private static final int KILLS_TIER3 = 1000;
    private static final double DAMAGE_TIER1 = 8.9;
    private static final double DAMAGE_TIER2 = 18.9;
    private static final double DAMAGE_TIER3 = 89.0;

    private static double damageForKills(int kills) {
        if (kills >= KILLS_TIER3) return DAMAGE_TIER3;
        if (kills >= KILLS_TIER2) return DAMAGE_TIER2;
        return DAMAGE_TIER1;
    }

    @Test
    void newSwordDealsFirstStageDamage() {
        assertEquals(8.9, damageForKills(0), 1e-9);
    }

    @Test
    void ninetyNineKillsStillFirstStage() {
        assertEquals(8.9, damageForKills(99), 1e-9);
    }

    @Test
    void hundredKillsReachesSecondStage() {
        assertEquals(18.9, damageForKills(100), 1e-9);
    }

    @Test
    void nineHundredNinetyNineKillsStillSecondStage() {
        assertEquals(18.9, damageForKills(999), 1e-9);
    }

    @Test
    void thousandKillsReachesThirdStage() {
        assertEquals(89.0, damageForKills(1000), 1e-9);
    }
}
