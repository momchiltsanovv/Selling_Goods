import java.util.Map;
import java.util.HashMap;
import java.util.Collections;

public class Buyer {
    private final String name;
    private final Map<String, Integer> basket; // Product name -> quantity

    public Buyer(String name) {
        this.name = name;
        this.basket = new HashMap<>();
    }

    public synchronized void addToBasket(String productName, int quantity) {
        basket.put(productName, basket.getOrDefault(productName, 0) + quantity);
    }

    // Връща синхронизирана кошницата - безопасна за четене и писане
    // Това позволява модификации на върнатият map, което ще промени оригиналната кошница
    public Map<String, Integer> getBasket() {
        return Collections.synchronizedMap(basket);
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Buyer: " + name + ", Basket: " + basket;
    }
}

