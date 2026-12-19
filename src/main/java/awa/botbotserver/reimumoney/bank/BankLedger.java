package awa.botbotserver.reimumoney.bank;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

public class BankLedger {
    private final Map<UUID, long[]> balances = new HashMap<>();

    public CoinAmounts balanceOf(UUID playerId) {
        long[] amounts = balances.get(Objects.requireNonNull(playerId));
        return amounts == null ? CoinAmounts.ZERO : new CoinAmounts(amounts[0], amounts[1], amounts[2], amounts[3]);
    }

    public long balanceOf(UUID playerId, CoinType type) {
        Objects.requireNonNull(type);
        long[] amounts = balances.get(Objects.requireNonNull(playerId));
        return amounts == null ? 0L : amounts[type.ordinal()];
    }

    public boolean credit(UUID playerId, CoinType type, long amount) {
        Objects.requireNonNull(playerId);
        Objects.requireNonNull(type);
        if (amount <= 0) {
            throw new IllegalArgumentException("增加数量必须为正数");
        }
        long[] amounts = balances.get(playerId);
        long current = amounts == null ? 0L : amounts[type.ordinal()];
        long updated;
        try {
            updated = Math.addExact(current, amount);
        } catch (ArithmeticException overflow) {
            return false;
        }
        if (amounts == null) {
            amounts = new long[CoinType.values().length];
            balances.put(playerId, amounts);
        }
        amounts[type.ordinal()] = updated;
        return true;
    }

    public boolean debit(UUID playerId, CoinType type, long amount) {
        Objects.requireNonNull(playerId);
        Objects.requireNonNull(type);
        if (amount <= 0) {
            throw new IllegalArgumentException("扣除数量必须为正数");
        }
        long[] amounts = balances.get(playerId);
        if (amounts == null || amounts[type.ordinal()] < amount) {
            return false;
        }
        amounts[type.ordinal()] -= amount;
        if (balanceOf(playerId).isZero()) {
            balances.remove(playerId);
        }
        return true;
    }

    public Map<UUID, CoinAmounts> entries() {
        Map<UUID, CoinAmounts> snapshot = new HashMap<>();
        balances.forEach((playerId, unused) -> snapshot.put(playerId, balanceOf(playerId)));
        return Collections.unmodifiableMap(snapshot);
    }
}
