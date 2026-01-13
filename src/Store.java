import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Store {

    private final Map<String, Integer> inventory;
    private final Map<String, Product> products;

    public Store() {
        this.inventory = new ConcurrentHashMap<>();
        this.products = new ConcurrentHashMap<>();
    }

    //Add a product to the store with initial quantity
    public void addProduct(Product product, int quantity) {
        products.put(product.name(), product);
        inventory.put(product.name(), quantity);
    }

    public synchronized boolean sellProducts(Map<String, Integer> basket) {
        // Проверка за наличност
        for (Map.Entry<String, Integer> item : basket.entrySet()) {
            String productName = item.getKey();
            int requestedQuantity = item.getValue();
            int availableQuantity = inventory.getOrDefault(productName, 0);

            if (availableQuantity < requestedQuantity) {
                return false;
            }
        }

        // If all items are available, proceed with the sale
        for (Map.Entry<String, Integer> item : basket.entrySet()) {
            String productName = item.getKey();
            int quantity = item.getValue();
            int currentQuantity = inventory.get(productName);
            inventory.put(productName, currentQuantity - quantity);
        }

        return true;
    }


    public int getQuantity(String productName) {
        return inventory.getOrDefault(productName, 0);
    }

    public Product getProduct(String productName) {
        return products.get(productName);
    }

    public void displayInventory() {
        System.out.println("\n=== Store Inventory ===");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            Product product = products.get(entry.getKey());
            System.out.println(entry.getKey() + ": " + entry.getValue() + " units " +
                                       (product != null ? product.toString() : ""));
        }
        System.out.println("======================\n");
    }
}

