import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private ArrayList<StoreItem> catalog;
    private Scanner scanner;

    public Main() {
        this.catalog = new ArrayList<>();
        this.scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main app = new Main();

        TradingCard card = new TradingCard(
                "TC-101", "Demonic Tutor", 38.50, 2,
                "Magic: The Gathering", "Rare", "Near Mint"
        );
        ComicBook comic = new ComicBook(
                "CB-204", "The Amazing Spider-Man", 14.99, 5,
                300, "Marvel", false
        );

        app.catalog.add(card);
        app.catalog.add(comic);

        System.out.println("=== Store Catalog Skeleton ===");
        app.listItems();
    }

    private void displayMenu() {
        // TODO: Implement interactive menu
    }

    private void addItem() {
        // TODO: Implement adding items
    }

    private void listItems() {
        for (StoreItem item : catalog) {
            System.out.println(item);
        }
    }

    private void searchItems() {
        // TODO: Implement searching items
    }

    private void exportToCsv() {
        CsvExporter exporter = new CsvExporter();
        exporter.exportCatalog(new ArrayList<StoreItem>(catalog), "catalog.csv");
    }
}