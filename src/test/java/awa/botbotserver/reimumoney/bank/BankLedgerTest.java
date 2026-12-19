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
    void newAccountStartsAtZero() {
        assertEquals(0L, new BankLedger().balanceOf(alice));
    }

    @Test
    void creditAndDebitUpdateOnlyTheTargetAccount() {
        BankLedger ledger = new BankLedger();
        assertTrue(ledger.credit(alice, 12345L));
        assertTrue(ledger.debit(alice, 345L));
        assertEquals(12000L, ledger.balanceOf(alice));
        assertEquals(0L, ledger.balanceOf(bob));
    }

    @Test
    void debitRejectsInsufficientBalanceWithoutChangingIt() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, 50L);
        assertFalse(ledger.debit(alice, 51L));
        assertEquals(50L, ledger.balanceOf(alice));
    }

    @Test
    void creditRejectsOverflowWithoutChangingBalance() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, Long.MAX_VALUE);
        assertFalse(ledger.credit(alice, 1L));
        assertEquals(Long.MAX_VALUE, ledger.balanceOf(alice));
    }

    @Test
    void debitToZeroRemovesEmptyBalance() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, 10L);
        assertTrue(ledger.debit(alice, 10L));
        assertEquals(0L, ledger.balanceOf(alice));
        assertFalse(ledger.entries().containsKey(alice));
    }

    @Test
    void entriesExposeEveryPositiveBalanceWithoutMutation() {
        BankLedger ledger = new BankLedger();
        ledger.credit(alice, 999L);
        ledger.credit(bob, Long.MAX_VALUE);
        assertEquals(999L, ledger.entries().get(alice));
        assertEquals(Long.MAX_VALUE, ledger.entries().get(bob));
        assertThrows(UnsupportedOperationException.class, () -> ledger.entries().put(alice, 1L));
    }

    @Test
    void nonPositiveAmountsAreRejected() {
        BankLedger ledger = new BankLedger();
        assertThrows(IllegalArgumentException.class, () -> ledger.credit(alice, 0L));
        assertThrows(IllegalArgumentException.class, () -> ledger.debit(alice, -1L));
    }
}
