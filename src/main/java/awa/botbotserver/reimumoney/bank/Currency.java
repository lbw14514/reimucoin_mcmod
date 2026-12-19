package awa.botbotserver.reimumoney.bank;

import java.util.Locale;

public final class Currency {
    public static final long ALUMINUM = 1L;
    public static final long IRON = 10L;
    public static final long COPPER = 100L;
    public static final long GOLD = 1000L;

    public record Breakdown(long gold, long copper, long iron, long aluminum) {
    }

    private Currency() {
    }

    public static Breakdown breakdown(long total) {
        if (total < 0) {
            throw new IllegalArgumentException("余额不能为负");
        }
        long gold = total / GOLD;
        long remainder = total % GOLD;
        long copper = remainder / COPPER;
        remainder %= COPPER;
        long iron = remainder / IRON;
        long aluminum = remainder % IRON;
        return new Breakdown(gold, copper, iron, aluminum);
    }

    public static String format(long amount) {
        return String.format(Locale.ROOT, "%,d", amount);
    }
}
