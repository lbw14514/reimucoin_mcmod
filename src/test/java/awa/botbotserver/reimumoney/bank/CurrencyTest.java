package awa.botbotserver.reimumoney.bank;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CurrencyTest {
    @Test
    void denominationValuesMatchDesign() {
        assertEquals(1L, Currency.ALUMINUM);
        assertEquals(10L, Currency.IRON);
        assertEquals(100L, Currency.COPPER);
        assertEquals(1000L, Currency.GOLD);
    }

    @Test
    void breakdownCarriesAtTenWithinEachTier() {
        assertEquals(new Currency.Breakdown(12, 3, 4, 5), Currency.breakdown(12345));
    }

    @Test
    void zeroBalanceBreaksDownToZero() {
        assertEquals(new Currency.Breakdown(0, 0, 0, 0), Currency.breakdown(0));
    }

    @Test
    void negativeBalanceIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> Currency.breakdown(-1));
    }

    @Test
    void largeAmountsUseGroupedDigits() {
        assertEquals("9,223,372,036,854,775,807", Currency.format(Long.MAX_VALUE));
    }
}
