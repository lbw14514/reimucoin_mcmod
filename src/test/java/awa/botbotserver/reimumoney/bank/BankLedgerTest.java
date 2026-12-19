package awa.botbotserver.reimumoney.bank;

import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class BankLedgerTest {
    private final UUID alice = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private final UUID bob = UUID.fromString("00000000-0000-0000-0000-000000000002");

    @Test
    void newAccountStartsAtZeroForEveryCoin() {
        CoinAmounts balance = new BankLedger().balanceOf(alice);
        assertEquals(CoinAmounts.ZERO, balance);
    }

    @Test
    void givingOneGoldDoesNotCreateCopper() {
        BankLedger ledger = new BankLedger();
        assertTrue(ledger.credit(alice, CoinType.GOLD, 1L));
        assertEquals(1L, ledger.balanceOf(alice, CoinType.GOLD));
        assertEquals(0L, ledger.balanceOf(alice, CoinType.COPPER));
    }

    @Test
    void givingTenCopperStaysTenCopper() {
        BankLedger ledger = new BankLedger();
        assertTrue(ledger.credit(alice, CoinType.COPPER, 10L));
        assertEquals(10L, ledger.balanceOf(alice, CoinType.COPPER));
        assertEquals(0L, ledger.balanceOf(alice, CoinType.GOLD));
    }

    @Test
    void debitOnlyChangesTheRequestedCoin() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, CoinType.GOLD, 5L);
        ledger.credit(alice, CoinType.COPPER, 5L);
        assertTrue(ledger.debit(alice, CoinType.GOLD, 2L));
        assertEquals(3L, ledger.balanceOf(alice, CoinType.GOLD));
        assertEquals(5L, ledger.balanceOf(alice, CoinType.COPPER));
    }

    @Test
    void insufficientCopperDoesNotTouchGold() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, CoinType.GOLD, 1L);
        assertFalse(ledger.debit(alice, CoinType.COPPER, 1L));
        assertEquals(1L, ledger.balanceOf(alice, CoinType.GOLD));
        assertEquals(0L, ledger.balanceOf(alice, CoinType.COPPER));
    }

    @Test
    void overflowOnlyRejectsThatCoin() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, CoinType.GOLD, Long.MAX_VALUE);
        ledger.credit(alice, CoinType.IRON, 7L);
        assertFalse(ledger.credit(alice, CoinType.GOLD, 1L));
        assertEquals(Long.MAX_VALUE, ledger.balanceOf(alice, CoinType.GOLD));
        assertEquals(7L, ledger.balanceOf(alice, CoinType.IRON));
    }

    @Test
    void accountIsRemovedOnlyWhenAllFourCoinsAreZero() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, CoinType.GOLD, 1L);
        ledger.credit(alice, CoinType.ALUMINUM, 1L);
        ledger.debit(alice, CoinType.GOLD, 1L);
        assertTrue(ledger.entries().containsKey(alice));
        ledger.debit(alice, CoinType.ALUMINUM, 1L);
        assertFalse(ledger.entries().containsKey(alice));
    }

    @Test
    void entriesExposeImmutableBalancesPerPlayer() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, CoinType.GOLD, 999L);
        ledger.credit(bob, CoinType.COPPER, Long.MAX_VALUE);
        assertEquals(new CoinAmounts(999L, 0L, 0L, 0L), ledger.entries().get(alice));
        assertEquals(new CoinAmounts(0L, Long.MAX_VALUE, 0L, 0L), ledger.entries().get(bob));
        assertThrows(UnsupportedOperationException.class, () -> ledger.entries().put(alice, CoinAmounts.ZERO));
    }

    @Test
    void nonPositiveAmountsAreRejected() {
        BankLedger ledger = new BankLedger();
        assertThrows(IllegalArgumentException.class, () -> ledger.credit(alice, CoinType.GOLD, 0L));
        assertThrows(IllegalArgumentException.class, () -> ledger.debit(alice, CoinType.COPPER, -1L));
    }
}
