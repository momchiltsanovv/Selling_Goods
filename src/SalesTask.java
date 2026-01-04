import java.util.List;

// Class that implements Runnable to process buyer purchases
// Following the pattern from the PDF (page 12-13)
public class SalesTask implements Runnable {
    private final Store store;
    private final List<Buyer> buyers;
    
    public SalesTask(Store store, List<Buyer> buyers) {
        this.store = store;
        this.buyers = buyers;
    }
    
    // Entry point for thread (as shown in PDF)
    public void run() {
        for (Buyer buyer : buyers) {
            try {
                // Each sale is processed by this thread
                System.out.println(Thread.currentThread().getName() + " processing " + buyer.getName() + 
                                 " with basket: " + buyer.getBasket());
                
                // Attempt to sell products from the buyer's basket
                // The sellProducts method is synchronized (as shown in PDF pages 10-11)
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

