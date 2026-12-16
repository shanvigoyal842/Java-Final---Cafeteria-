
public class CafeteriaTester {

    public static void main(String[] args) {

        // TEST 1: MenuItem class
        System.out.println("TEST 1: MenuItem");

        MenuItem burger = new MenuItem("Burger", 5.50);
        MenuItem pizza = new MenuItem("Pizza", 3.00);
        MenuItem water = new MenuItem("Water", 0.00);

        System.out.println(burger.getName());
        System.out.println(burger.getPrice());
        System.out.println(pizza.getName());
        System.out.println(pizza.getPrice());
        System.out.println(water.getPrice());

        System.out.println(burger.toString());

        // Edge cases for MenuItem
        System.out.println("\nMenuItem Edge Cases:");

        try {
            new MenuItem(null, 5.00);
            System.out.println("FAILED: Null name accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASSED: Null name rejected");
        }

        try {
            new MenuItem("", 5.00);
            System.out.println("FAILED: Empty name accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASSED: Empty name rejected");
        }

        try {
            new MenuItem("Burger", -1.00);
            System.out.println("FAILED: Negative price accepted");
        } catch (IllegalArgumentException e) {
            System.out.println("PASSED: Negative price rejected");
        }

        // TEST 2: Order class
        System.out.println("\nTEST 2: Order");

        Order order1 = new Order("Anna", burger, 2);
        Order order2 = new Order("Luka", pizza, 3);
        Order order3 = new Order("Maria", water, 1);

        System.out.println(order1.getCustomerName());
        System.out.println(order1.getItem().getName());
        System.out.println(order1.getQuantity());
        System.out.println(order1.calculateTotal());

        System.out.println("\nMore Order Tests:");

        System.out.println("Expected total: 11.00");
        System.out.println("Actual total: " + order1.calculateTotal());

        System.out.println("Expected total: 9.00");
        System.out.println("Actual total: " + order2.calculateTotal());

        System.out.println("Expected total: 0.00");
        System.out.println("Actual total: " + order3.calculateTotal());

        // TEST 3: OrderManager
        System.out.println("\nTEST 3: OrderManager");

        OrderManager manager = new OrderManager();

        // Test empty queue
        System.out.println("Initial pending orders: "
                + manager.getPendingOrders().size());

        System.out.println("Initial order history: "
                + manager.getOrderHistory().size());

        System.out.println("Processing empty queue: "
                + manager.processOrder());

        // Test placing orders
        System.out.println("\nPlacing Orders:");

        System.out.println(manager.placeOrder(order1));
        System.out.println(manager.placeOrder(order2));
        System.out.println(manager.placeOrder(order3));

        // Test null order
        System.out.println("\nTesting Null Order:");

        System.out.println("Null order accepted: "
                + manager.placeOrder(null));

        // Check queue and history
        System.out.println("\nPending Orders:");
        System.out.println(manager.getPendingOrders().size());

        System.out.println("\nOrder History:");
        System.out.println(manager.getOrderHistory().size());

        // TEST 4: FIFO Processing
        System.out.println("\nTEST 4: FIFO Processing");

        System.out.println("First order should be Anna:");
        Order processed1 = manager.processOrder();
        System.out.println(processed1.getCustomerName());

        System.out.println("Second order should be Luka:");
        Order processed2 = manager.processOrder();
        System.out.println(processed2.getCustomerName());

        System.out.println("Third order should be Maria:");
        Order processed3 = manager.processOrder();
        System.out.println(processed3.getCustomerName());

        // TEST 5: Queue after processing
        System.out.println("\nTEST 5: Queue After Processing");

        System.out.println("Expected pending orders: 0");
        System.out.println("Actual pending orders: "
                + manager.getPendingOrders().size());

        System.out.println("Processing empty queue again:");
        System.out.println(manager.processOrder());

        // TEST 6: Order History
        System.out.println("\nTEST 6: Order History");

        System.out.println("Expected history size: 3");
        System.out.println("Actual history size: "
                + manager.getOrderHistory().size());

        System.out.println("\nChecking History:");

        for (Order order : manager.getOrderHistory()) {
            System.out.println(order.getCustomerName());
        }

        // TEST 7: Adding orders after processing
        System.out.println("\nTEST 7: Adding More Orders");

        Order order4 = new Order("John", burger, 1);

        manager.placeOrder(order4);

        System.out.println("New pending orders: "
                + manager.getPendingOrders().size());

        System.out.println("New history size: "
                + manager.getOrderHistory().size());

        System.out.println("Processing new order:");
        System.out.println(manager.processOrder().getCustomerName());

        System.out.println("\nFinal pending orders: "
                + manager.getPendingOrders().size());

        System.out.println("Final history size: "
                + manager.getOrderHistory().size());

        System.out.println("\nALL TESTS COMPLETED!");

    }
}
