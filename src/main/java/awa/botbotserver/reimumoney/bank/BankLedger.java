package awa.botbotserver.reimumoney.bank;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class BankLedger {
    private final Map<UUID, Long> balances = new HashMap<>();

    public long balanceOf(UUID playerId) {
        return balances.getOrDefault(Objects.requireNonNull(playerId), 0L);
    }

    public boolean credit(UUID playerId, long amount) {
        Objects.requireNonNull(playerId);
        if (amount <= 0) {
            throw new IllegalArgumentException("增加金额必须为正数");
        }
        long current = balanceOf(playerId);
        long updated;
        try {
            updated = Math.addExact(current, amount);
        } catch (ArithmeticException overflow) {
            return false;
        }
        balances.put(playerId, updated);
        return true;
    }

    public boolean debit(UUID playerId, long amount) {
        Objects.requireNonNull(playerId);
        if (amount <= 0) {
            throw new IllegalArgumentException("扣除金额必须为正数");
        }
        long current = balanceOf(playerId);
        if (current < amount) {
            return false;
        }
        long updated = current - amount;
        if (updated == 0) {
            balances.remove(playerId);
        } else {
            balances.put(playerId, updated);
        }
        return true;
    }

    public Map<UUID, Long> entries() {
        return Collections.unmodifiableMap(balances);
    }
}
