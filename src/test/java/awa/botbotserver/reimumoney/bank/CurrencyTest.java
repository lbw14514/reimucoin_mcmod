package awa.botbotserver.reimumoney.bank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CurrencyTest {
    @Test
    void zeroFormatsAsZero() {
        assertEquals("0", Currency.format(0L));
    }

    @Test
    void largeAmountsUseGroupedDigits() {
        assertEquals("9,223,372,036,854,775,807", Currency.format(Long.MAX_VALUE));
    }

    @Test
    void coinAmountsKeepFourIndependentFields() {
        CoinAmounts amounts = CoinAmounts.ZERO.with(CoinType.GOLD, 1L).with(CoinType.COPPER, 10L);
        assertEquals(1L, amounts.gold());
        assertEquals(10L, amounts.copper());
        assertEquals(0L, amounts.iron());
        assertEquals(0L, amounts.aluminum());
    }

    @Test
    void negativeCoinAmountIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> CoinAmounts.ZERO.with(CoinType.IRON, -1L));
    }
}
