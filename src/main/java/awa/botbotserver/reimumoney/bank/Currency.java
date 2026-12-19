package awa.botbotserver.reimumoney.bank;

import java.util.Locale;

public final class Currency {
    private Currency() {
    }

    public static String format(long amount) {
        return String.format(Locale.ROOT, "%,d", amount);
    }
}
