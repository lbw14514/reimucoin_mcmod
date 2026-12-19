package awa.botbotserver.reimumoney.bank;

public record CoinAmounts(long gold, long copper, long iron, long aluminum) {
    public static final CoinAmounts ZERO = new CoinAmounts(0L, 0L, 0L, 0L);

    public long amount(CoinType type) {
        return switch (type) {
            case GOLD -> gold;
            case COPPER -> copper;
            case IRON -> iron;
            case ALUMINUM -> aluminum;
        };
    }

    public CoinAmounts with(CoinType type, long value) {
        if (value < 0) {
            throw new IllegalArgumentException("余额不能为负");
        }
        return switch (type) {
            case GOLD -> new CoinAmounts(value, copper, iron, aluminum);
            case COPPER -> new CoinAmounts(gold, value, iron, aluminum);
            case IRON -> new CoinAmounts(gold, copper, value, aluminum);
            case ALUMINUM -> new CoinAmounts(gold, copper, iron, value);
        };
    }

    public boolean isZero() {
        return gold == 0L && copper == 0L && iron == 0L && aluminum == 0L;
    }
}
