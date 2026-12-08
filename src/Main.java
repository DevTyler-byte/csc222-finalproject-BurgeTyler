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
        app.displayMenu();
    }

    private void displayMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n=== Tyler's Tabletop Shop Menu ===");
            System.out.println("1 - Add new item");
            System.out.println("2 - List all items");
            System.out.println("0 - Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addItem();
                    break;
                case "2":
                    listItems();
                    break;
                case "0":
                    running = false;
                    System.out.println("Exiting menu. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid selection. Please enter 1, 2, or 0.");
            }
        }
    }

    private void addItem() {
        System.out.println("\nSelect item type to add:");
        System.out.println("1 - Trading Card");
        System.out.println("2 - Comic Book");
        System.out.print("Choice: ");
        String typeChoice = scanner.nextLine().trim();

        if (!typeChoice.equals("1") && !typeChoice.equals("2")) {
            System.out.println("Invalid item type. Returning to menu.");
            return;
        }

        try {
            System.out.print("Enter SKU: ");
            String sku = scanner.nextLine().trim();

            System.out.print("Enter title: ");
            String title = scanner.nextLine().trim();

            System.out.print("Enter price: ");
            double price = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter stock quantity: ");
            int stockQty = Integer.parseInt(scanner.nextLine().trim());

            if (typeChoice.equals("1")) {
                System.out.print("Enter game name: ");
                String gameName = scanner.nextLine().trim();

                System.out.print("Enter rarity: ");
                String rarity = scanner.nextLine().trim();

                System.out.print("Enter condition: ");
                String condition = scanner.nextLine().trim();

                TradingCard newCard = new TradingCard(
                        sku, title, price, stockQty, gameName, rarity, condition
                );
                catalog.add(newCard);
                System.out.println("Added Trading Card: " + newCard);
            } else {
                System.out.print("Enter issue number: ");
                int issueNumber = Integer.parseInt(scanner.nextLine().trim());

                System.out.print("Enter publisher: ");
                String publisher = scanner.nextLine().trim();

                System.out.print("Is it graded? (true/false): ");
                boolean graded = Boolean.parseBoolean(scanner.nextLine().trim());

                ComicBook newComic = new ComicBook(
                        sku, title, price, stockQty, issueNumber, publisher, graded
                );
                catalog.add(newComic);
                System.out.println("Added Comic Book: " + newComic);
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input (price, quantity, or issue number). Item was not added.");
        }
    }

    private void listItems() {
        System.out.println("\n--- Catalog Items (" + catalog.size() + ") ---");
        if (catalog.isEmpty()) {
            System.out.println("No items currently in catalog.");
            return;
        }
        for (int i = 0; i < catalog.size(); i++) {
            System.out.println((i + 1) + ". " + catalog.get(i));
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