import java.util.Queue;
import java.util.LinkedList;
import java.util.ArrayList;


public class OrderManager implements OrderProcessor {

    private Queue<Order> orderQueue;
    private ArrayList<Order> orderHistory;

   
    public OrderManager() {
        orderQueue = new LinkedList<>();
        orderHistory = new ArrayList<>();
    }

   
    @Override
    public boolean placeOrder(Order order) {
        if (order == null) {
            return false;
        }

        orderQueue.add(order);
        orderHistory.add(order);

        return true;
    }

   
    @Override
    public Order processOrder() {
        if (orderQueue.isEmpty()) {
            return null;
        }

        return orderQueue.remove();
    }
  
    public Queue<Order> getPendingOrders() {
        return new LinkedList<>(orderQueue);
    }

   
    public ArrayList<Order> getOrderHistory() {
        return new ArrayList<>(orderHistory);
    }
}

