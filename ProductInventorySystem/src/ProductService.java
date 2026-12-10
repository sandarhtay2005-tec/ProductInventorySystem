import java.util.*;
import java.util.stream.Collectors;

public class ProductService {
    private final List<Product> products = new ArrayList<>();

    public void initializeProducts() {
        products.clear();
        products.add(new Product(101, "Laptop", "Electronics", 1200.00, 5));
        products.add(new Product(102, "Mouse", "Electronics", 25.00, 50));
        products.add(new Product(103, "Keyboard", "Electronics", 75.00, 20));
        products.add(new Product(104, "Rice", "Food", 30.00, 100));
        products.add(new Product(105, "Coffee", "Food", 15.00, 0));
        products.add(new Product(106, "Chair", "Furniture", 150.00, 10));
        products.add(new Product(107, "Table", "Furniture", 250.00, 4));
        products.add(new Product(108, "Monitor", "Electronics", 300.00, 8));
        products.add(new Product(109, "Tea", "Food", 10.00, 40));
        products.add(new Product(110, "Desk", "Furniture", 200.00, 0));
    }

    // Required CRUD methods
    public boolean addProduct(Product product) {
        boolean duplicate = products.stream().anyMatch(p -> p.getId() == product.getId());
        if (duplicate) {
            return false;
        }
        return products.add(product);
    }

    public Optional<Product> getProductById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    public boolean updateProduct(Product product) {
        Optional<Product> found = getProductById(product.getId());
        if (found.isEmpty()) {
            return false;
        }
        Product existing = found.get();
        existing.setName(product.getName());
        existing.setCategory(product.getCategory());
        existing.setPrice(product.getPrice());
        existing.setQuantity(product.getQuantity());
        return true;
    }

    public boolean deleteProduct(int id) {
        return products.removeIf(p -> p.getId() == id);
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    public int getProductCount() {
        return products.size();
    }

    public void displayAllProducts() {
        for (Product product : products) {
            product.displayProduct();
        }
    }

    // Exercise 1 - Filter products
    public List<Product> filterByCategory(String category) {
        return products.stream()
                .filter(p -> p.getCategory().equals(category))
                .collect(Collectors.toList());
    }

    public List<Product> filterByPriceAbove(double price) {
        return products.stream()
                .filter(p -> p.getPrice() > price)
                .collect(Collectors.toList());
    }

    public List<Product> filterByQuantityBelow(int quantity) {
        return products.stream()
                .filter(p -> p.getQuantity() < quantity)
                .collect(Collectors.toList());
    }

    public List<Product> filterByPriceBetween(double min, double max) {
        return products.stream()
                .filter(p -> p.getPrice() >= min && p.getPrice() <= max)
                .collect(Collectors.toList());
    }

    // Exercise 2 - Sort products
    public List<Product> sortByPriceAsc() {
        return products.stream()
                .sorted((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()))
                .collect(Collectors.toList());
    }

    public List<Product> sortByPriceDesc() {
        return products.stream()
                .sorted((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()))
                .collect(Collectors.toList());
    }

    public List<Product> sortByQuantityAsc() {
        return products.stream()
                .sorted((p1, p2) -> Integer.compare(p1.getQuantity(), p2.getQuantity()))
                .collect(Collectors.toList());
    }

    public List<Product> sortByName() {
        return products.stream()
                .sorted((p1, p2) -> p1.getName().compareTo(p2.getName()))
                .collect(Collectors.toList());
    }

    public List<Product> sortByCategoryThenPrice() {
        return products.stream()
                .sorted(Comparator.comparing(Product::getCategory)
                        .thenComparingDouble(Product::getPrice))
                .collect(Collectors.toList());
    }

    // Exercise 3 - Calculate inventory totals
    public double calculateTotalInventoryValue() {
        return products.stream()
                .mapToDouble(Product::getTotalValue)
                .sum();
    }

    public int calculateTotalQuantity() {
        return products.stream()
                .mapToInt(Product::getQuantity)
                .sum();
    }

    public double calculateAveragePrice() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0.0);
    }

    // Exercise 4 - Find minimum and maximum
    public Optional<Product> findMostExpensive() {
        return products.stream()
                .max((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));
    }

    public Optional<Product> findCheapest() {
        return products.stream()
                .min((p1, p2) -> Double.compare(p1.getPrice(), p2.getPrice()));
    }

    public Optional<Product> findHighestStock() {
        return products.stream()
                .max((p1, p2) -> Integer.compare(p1.getQuantity(), p2.getQuantity()));
    }

    public Optional<Product> findLowestStock() {
        return products.stream()
                .min((p1, p2) -> Integer.compare(p1.getQuantity(), p2.getQuantity()));
    }

    // Exercise 5 - Map product data
    public List<String> getProductNames() {
        return products.stream()
                .map(Product::getName)
                .collect(Collectors.toList());
    }

    public List<Integer> getProductIds() {
        return products.stream()
                .map(Product::getId)
                .collect(Collectors.toList());
    }

    public List<String> getCategories() {
        return products.stream()
                .map(Product::getCategory)
                .collect(Collectors.toList());
    }

    public List<Double> getPrices() {
        return products.stream()
                .map(Product::getPrice)
                .collect(Collectors.toList());
    }

    public List<String> getUpperCaseNames() {
        return products.stream()
                .map(p -> p.getName().toUpperCase())
                .collect(Collectors.toList());
    }

    // Exercise 6 - Group by category
    public Map<String, List<Product>> groupByCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getCategory));
    }

    public Map<String, Long> countByCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
    }

    public Map<String, Double> totalValueByCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.summingDouble(Product::getTotalValue)
                ));
    }

    // Exercise 7 - Reduce
    public int reduceTotalQuantity() {
        return products.stream()
                .map(Product::getQuantity)
                .reduce(0, Integer::sum);
    }

    public double reduceTotalValue() {
        return products.stream()
                .map(Product::getTotalValue)
                .reduce(0.0, Double::sum);
    }

    // Exercise 8 - Partition products
    public Map<Boolean, List<Product>> partitionByStock() {
        return products.stream()
                .collect(Collectors.partitioningBy(p -> p.getQuantity() > 0));
    }

    // Additional Challenges (1 - 10)
    // 1. Find the top 3 most expensive products
    public List<Product> top3MostExpensive() {
        return products.stream()
                .sorted((p1, p2) -> Double.compare(p2.getPrice(), p1.getPrice()))
                .limit(3)
                .collect(Collectors.toList());
    }

    // 2. Find names starting with M
    public List<String> namesStartingWithM() {
        return products.stream()
                .map(Product::getName)
                .filter(name -> name.startsWith("M"))
                .collect(Collectors.toList());
    }

    // 3. Count products in each category
    public Map<String, Long> countProductsPerCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
    }


    // 4. Calculate average price per category
    public Map<String, Double> averagePricePerCategory() {
        return products.stream()
                .collect(Collectors.groupingBy(
                        Product::getCategory,
                        Collectors.averagingDouble(Product::getPrice)
                ));
    }

    // 5. Find stock between 5 and 20
    public List<Product> stockBetween5And20() {
        return products.stream()
                .filter(p -> p.getQuantity() >= 5 && p.getQuantity() <= 20)
                .collect(Collectors.toList());
    }


    // 6. Convert products to a map keyed by ID
    public Map<Integer, Product> mapById() {
        return products.stream()
                .collect(Collectors.toMap(Product::getId, p -> p));
    }


    // 7. Find repeated product names
    public List<String> repeatedProductNames() {
        return products.stream()
                .collect(Collectors.groupingBy(Product::getName, Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }


    // 8. Check whether all prices are positive
    public boolean allPricesPositive() {
        return products.stream()
                .allMatch(p -> p.getPrice() > 0);
    }

    // 9. Check whether any product is out of stock
    public boolean anyProductOutOfStock() {
        return products.stream()
                .anyMatch(p -> p.getQuantity() == 0);
    }


    // 10. Display only the first five products
    public List<Product> firstFiveProducts() {
        return products.stream()
                .limit(5)
                .collect(Collectors.toList());
    }
}