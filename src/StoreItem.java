public class StoreItem {
    protected String sku;
    protected String title;
    protected double price;
    protected int stockQty;

    public StoreItem(String sku, String title, double price, int stockQty) {
        this.sku = sku;
        this.title = title;
        this.price = price;
        this.stockQty = stockQty;
    }

    public String getSku() {
        return sku;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public int getStockQty() {
        return stockQty;
    }

    public void setStockQty(int stockQty) {
        this.stockQty = stockQty;
    }

    public String toCsvRow() {
        return String.format("%s,%s,%.2f,%d", sku, title, price, stockQty);
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | $%.2f | Stock: %d", sku, title, price, stockQty);
    }
}