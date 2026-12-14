public interface OrderProcessor {
    boolean placeOrder(Order order);
    Order processOrder();
}
