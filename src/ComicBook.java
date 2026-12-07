public class ComicBook extends StoreItem {
    private int issueNumber;
    private String publisher;
    private boolean graded;

    public ComicBook(String sku, String title, double price, int stockQty,
                     int issueNumber, String publisher, boolean graded) {
        super(sku, title, price, stockQty);
        this.issueNumber = issueNumber;
        this.publisher = publisher;
        this.graded = graded;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }

    public boolean isGraded() {
        return graded;
    }

    @Override
    public String toCsvRow() {
        return String.format("ComicBook,%s,%s,%.2f,%d,%d,%s,%b",
                sku, title, price, stockQty, issueNumber, publisher, graded);
    }

    @Override
    public String toString() {
        String gradedLabel = graded ? "Graded" : "Raw";
        return super.toString() + String.format(" | Issue #%d | %s | %s",
                issueNumber, publisher, gradedLabel);
    }
}