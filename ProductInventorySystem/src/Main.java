import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductService service = new ProductService();
        service.initializeProducts();

        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            printMenu();
            System.out.print("Enter your choice: ");
            String input = scanner.nextLine().trim();

            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Enter Name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Enter Category: ");
                        String category = scanner.nextLine().trim();
                        System.out.print("Enter Price: ");
                        double price = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Enter Quantity: ");
                        int quantity = Integer.parseInt(scanner.nextLine().trim());

                        boolean added = service.addProduct(new Product(id, name, category, price, quantity));
                        if (added) {
                            System.out.println("Product added.");
                        } else {
                            System.out.println("Duplicate ID. Product not added.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input format.");
                    }
                    break;

                case 2:
                    service.displayAllProducts();
                    break;

                case 3:
                    try {
                        System.out.print("Enter ID: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        service.getProductById(id)
                                .ifPresentOrElse(
                                        Product::displayProduct,
                                        () -> System.out.println("Product not found.")
                                );
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;

                case 4:
                    try {
                        System.out.print("Enter ID to update: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Enter New Name: ");
                        String name = scanner.nextLine().trim();
                        System.out.print("Enter New Category: ");
                        String category = scanner.nextLine().trim();
                        System.out.print("Enter New Price: ");
                        double price = Double.parseDouble(scanner.nextLine().trim());
                        System.out.print("Enter New Quantity: ");
                        int quantity = Integer.parseInt(scanner.nextLine().trim());

                        boolean updated = service.updateProduct(new Product(id, name, category, price, quantity));
                        if (updated) {
                            System.out.println("Product updated.");
                        } else {
                            System.out.println("Product not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input format.");
                    }
                    break;

                case 5:
                    try {
                        System.out.print("Enter ID to delete: ");
                        int id = Integer.parseInt(scanner.nextLine().trim());
                        boolean deleted = service.deleteProduct(id);
                        if (deleted) {
                            System.out.println("Product deleted.");
                        } else {
                            System.out.println("Product not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Category: ");
                    String category = scanner.nextLine().trim();
                    service.filterByCategory(category).forEach(Product::displayProduct);
                    break;

                case 7:
                    service.sortByPriceAsc().forEach(Product::displayProduct);
                    break;

                case 8:
                    service.findMostExpensive()
                            .ifPresentOrElse(
                                    Product::displayProduct,
                                    () -> System.out.println("No products found.")
                            );
                    break;

                case 9:
                    service.findCheapest()
                            .ifPresentOrElse(
                                    Product::displayProduct,
                                    () -> System.out.println("No products found.")
                            );
                    break;

                case 10:
                    System.out.println("Total Inventory Value: " + service.calculateTotalInventoryValue());
                    break;

                case 11:
                    System.out.println("Average Product Price: " + service.calculateAveragePrice());
                    break;

                case 12:
                    Map<String, List<Product>> grouped = service.groupByCategory();
                    grouped.forEach((cat, list) -> {
                        System.out.println("Category: " + cat);
                        list.forEach(Product::displayProduct);
                    });
                    break;

                case 13:
                    service.partitionByStock().get(false).forEach(Product::displayProduct);
                    break;

                case 14:
                    service.filterByQuantityBelow(10).forEach(Product::displayProduct);
                    break;

                case 15:
                    Map<String, Long> counts = service.countByCategory();
                    System.out.println("Total products: " + service.getProductCount());
                    System.out.println("Total quantity: " + service.calculateTotalQuantity());
                    System.out.println("Total inventory value: " + service.calculateTotalInventoryValue());
                    System.out.println("Average unit price: " + service.calculateAveragePrice());
                    service.findMostExpensive().ifPresent(p ->
                            System.out.println("Most expensive product: " + p.getName() + " - " + p.getPrice()));
                    service.findCheapest().ifPresent(p ->
                            System.out.println("Cheapest product: " + p.getName() + " - " + p.getPrice()));
                    System.out.println("Electronics count: " + counts.getOrDefault("Electronics", 0L));
                    System.out.println("Food count: " + counts.getOrDefault("Food", 0L));
                    System.out.println("Furniture count: " + counts.getOrDefault("Furniture", 0L));
                    System.out.println("Out-of-stock products: " + service.partitionByStock().get(false).size());
                    break;

                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("========================================");
        System.out.println("        PRODUCT INVENTORY SYSTEM");
        System.out.println("========================================");
        System.out.println("1. Add Product");
        System.out.println("2. View All Products");
        System.out.println("3. Search Product by ID");
        System.out.println("4. Update Product");
        System.out.println("5. Delete Product");
        System.out.println("----------------------------------------");
        System.out.println("6. Filter Products by Category");
        System.out.println("7. Sort Products by Price");
        System.out.println("8. Find Most Expensive Product");
        System.out.println("9. Find Cheapest Product");
        System.out.println("10. Calculate Total Inventory Value");
        System.out.println("11. Calculate Average Product Price");
        System.out.println("12. Group Products by Category");
        System.out.println("13. Display Out-of-Stock Products");
        System.out.println("14. Display Low-Stock Products");
        System.out.println("15. Product Statistics");
        System.out.println("0. Exit");
        System.out.println("========================================");
    }
}