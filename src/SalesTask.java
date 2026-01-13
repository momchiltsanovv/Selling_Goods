import java.util.List;

public class SalesTask implements Runnable {
    private final Store store;
    private final List<Buyer> buyers;
    
    public SalesTask(Store store, List<Buyer> buyers) {
        this.store = store;
        this.buyers = buyers;
    }
    

    public void run() {
        for (Buyer buyer : buyers) {
            try {
                // Всяка продажба се обработва от тази нишка
                System.out.println(Thread.currentThread().getName() + " processing " + buyer.getName() + 
                                 " with basket: " + buyer.getBasket());

                // Опит за продажба на продукти от кошницата на купувача
                // Методът sellProducts е синхронизиран
                boolean success = store.sellProducts(buyer.getBasket());
                
                if (success) {
                    System.out.println(Thread.currentThread().getName() + " - " + buyer.getName() + 
                                     " successfully purchased: " + buyer.getBasket());
                } else {
                    System.out.println(Thread.currentThread().getName() + " - " + buyer.getName() + 
                                     " could not complete purchase (insufficient stock): " + buyer.getBasket());
                }
            } catch (Exception e) {
                System.err.println("Error processing " + buyer.getName() + ": " + e.getMessage());
            }
        }
    }
}

