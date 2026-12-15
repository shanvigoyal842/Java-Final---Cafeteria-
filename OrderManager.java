import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayList;

/**
 * Manages cafeteria orders using a Queue and an ArrayList.
 */
public class OrderManager implements OrderProcessor {

    private Queue<Order> orderQueue;
    private ArrayList<Order> orderHistory;

    /**
     * Creates an empty queue and order history.
     */
    public OrderManager() {
        orderQueue = new LinkedList<>();
        orderHistory = new ArrayList<>();
    }

    /**
     * Adds an order to the queue and order history.
     * @param order the order being placed
     * @return true if successfully added
     */
    @Override
    public boolean placeOrder(Order order) {
        if (order == null) {
            return false;
        }

        orderQueue.add(order);
        orderHistory.add(order);

        return true;
    }

    /**
     * Processes the first order in the queue.
     * @return the completed order, or null if empty
     */
    @Override
    public Order processOrder() {
        if (orderQueue.isEmpty()) {
            return null;
        }

        return orderQueue.remove();
    }

    /**
     * Gets all pending orders.
     * @return a copy of the pending orders
     */
    public Queue<Order> getPendingOrders() {
        return new LinkedList<>(orderQueue);
    }

    /**
     * Gets all orders ever placed.
     * @return a copy of the order history
     */
    public ArrayList<Order> getOrderHistory() {
        return new ArrayList<>(orderHistory);
    }
}

