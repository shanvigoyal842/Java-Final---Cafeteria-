/**
 * Defines the basic operations for processing orders.
 */
public interface OrderProcessor {

    /**
     * Places a new order.
     * @param order the order being placed
     * @return true if the order was added
     */
    boolean placeOrder(Order order);

    /**
     * Processes the next pending order.
     * @return the completed order, or null if empty
     */
    Order processOrder();
}
