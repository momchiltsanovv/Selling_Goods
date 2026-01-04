import java.util.ArrayList;
import java.util.List;

public class Main {

    private static final int NUMBER_OF_THREADS = 4;
    
    public static void main(String[] args) {

        Store store = getStore();

        System.out.println("Initial Store Inventory:");
        store.displayInventory();

        List<Buyer> buyers = getBuyers();

        //Разпределяне на купувачите по нишките
        List<Thread> threads = new ArrayList<>();
        int buyersPerThread = buyers.size() / NUMBER_OF_THREADS;
        int remainingBuyers = buyers.size() % NUMBER_OF_THREADS;
        
        System.out.println("Starting sales process with " + buyers.size() + " buyers in " + NUMBER_OF_THREADS + " threads...\n");
        
        int buyerIndex = 0;
        for (int i = 0; i < NUMBER_OF_THREADS; i++) {
            // Изчислете колко купувачи ще обработи тази нишка
            int buyersForThisThread = buyersPerThread;
            if (i < remainingBuyers) {
                buyersForThisThread++; // Разпределяне на останалите купувачи
            }

            //Взимане на купувачите за тази нишка
            List<Buyer> threadBuyers = new ArrayList<>();
            for (int j = 0; j < buyersForThisThread && buyerIndex < buyers.size(); j++) {
                threadBuyers.add(buyers.get(buyerIndex++));
            }
            
            // Създаване на Runnable task
            SalesTask task = new SalesTask(store, threadBuyers);
            
            // Създаване на нишка с Runnable и име
            Thread thread = new Thread(task, "Thread-" + (i + 1));
            threads.add(thread);
        }
        
        //Старитиране на нишката
        for (Thread thread : threads) {
            thread.start(); 
        }
        
        //Изчакване на всички нишки да приключат с join()
        try {
            for (Thread thread : threads) {
                thread.join(); 
            }
            
            System.out.println("\nAll buyers have finished shopping!");
            
            System.out.println("\nFinal Store Inventory:");
            store.displayInventory();
            
        } catch (InterruptedException e) {
            System.err.println("Main thread interrupted: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

    private static List<Buyer> getBuyers() {
        List<Buyer> buyers = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            Buyer buyer = new Buyer("Buyer-" + i);

            buyer.addToBasket("Apple", (i % 3) + 1);
            buyer.addToBasket("Banana", (i % 2) + 1);
            if (i % 2 == 0) {
                buyer.addToBasket("Orange", 1);
            }
            if (i % 3 == 0) {
                buyer.addToBasket("Bread", 1);
            }
            if (i % 4 == 0) {
                buyer.addToBasket("Milk", 1);
            }
            buyers.add(buyer);
        }
        return buyers;
    }

    private static Store getStore() {
        Store store = new Store();

        Product apple = new Product("Apple", 1.50);
        Product banana = new Product("Banana", 0.80);
        Product orange = new Product("Orange", 1.20);
        Product bread = new Product("Bread", 2.50);
        Product milk = new Product("Milk", 3.00);

        store.addProduct(apple, 50);
        store.addProduct(banana, 40);
        store.addProduct(orange, 35);
        store.addProduct(bread, 30);
        store.addProduct(milk, 25);
        return store;
    }
}