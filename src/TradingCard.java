public class TradingCard extends StoreItem {
    private String gameName;
    private String rarity;
    private String condition;

    public TradingCard(String sku, String title, double price, int stockQty,
                       String gameName, String rarity, String condition) {
        super(sku, title, price, stockQty);
        this.gameName = gameName;
        this.rarity = rarity;
        this.condition = condition;
    }

    public String getGameName() {
        return gameName;
    }

    public String getRarity() {
        return rarity;
    }

    public String getCondition() {
        return condition;
    }

    @Override
    public String toCsvRow() {
        return String.format("TradingCard,%s,%s,%.2f,%d,%s,%s,%s",
                sku, title, price, stockQty, gameName, rarity, condition);
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Game: %s | Rarity: %s | Condition: %s",
                gameName, rarity, condition);
    }
}