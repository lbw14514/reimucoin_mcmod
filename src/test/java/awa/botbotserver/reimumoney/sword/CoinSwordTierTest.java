package awa.botbotserver.reimumoney.sword;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// 直接打 CoinSwordTier 的真实实现 源码阈值一改这里就红
class CoinSwordTierTest {

    @Test
    void zeroKillsIsFirstTier() {
        assertEquals(1, CoinSwordTier.tier(0));
    }

    @Test
    void ninetyNineKillsStaysFirstTier() {
        assertEquals(1, CoinSwordTier.tier(99));
    }

    @Test
    void hundredKillsIsSecondTier() {
        assertEquals(2, CoinSwordTier.tier(100));
    }

    @Test
    void nineHundredNinetyNineKillsStaysSecondTier() {
        assertEquals(2, CoinSwordTier.tier(999));
    }

    @Test
    void thousandKillsIsThirdTier() {
        assertEquals(3, CoinSwordTier.tier(1000));
    }

    @Test
    void negativeKillsFallsBackToFirstTier() {
        assertEquals(1, CoinSwordTier.tier(-1));
    }

    @Test
    void firstTierDealsEightPointNine() {
        assertEquals(8.9, CoinSwordTier.damageForTier(1), 1e-9);
    }

    @Test
    void secondTierDealsEighteenPointNine() {
        assertEquals(18.9, CoinSwordTier.damageForTier(2), 1e-9);
    }

    @Test
    void thirdTierDealsEightyNine() {
        assertEquals(89.0, CoinSwordTier.damageForTier(3), 1e-9);
    }

    @Test
    void unknownTierFallsBackToFirstTierDamage() {
        assertEquals(8.9, CoinSwordTier.damageForTier(0), 1e-9);
        assertEquals(8.9, CoinSwordTier.damageForTier(4), 1e-9);
    }
}
