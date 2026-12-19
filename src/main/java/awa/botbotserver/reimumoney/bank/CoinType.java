package awa.botbotserver.reimumoney.bank;

public enum CoinType {
    GOLD("gold"),
    COPPER("copper"),
    IRON("iron"),
    ALUMINUM("aluminum");

    private final String id;

    CoinType(String id) {
        this.id = id;
    }

    public String id() {
        return id;
    }
}
