public class CafeteriaTester {

    public static void main(String[] args) {

        // TEST 1: MenuItem class
        System.out.println("TEST 1: MenuItem");

        MenuItem burger = new MenuItem("Burger", 5.50);
        MenuItem pizza = new MenuItem("Pizza", 3.00);

        System.out.println(burger.getName());
        System.out.println(burger.getPrice());

        System.out.println(pizza.getName());
        System.out.println(pizza.getPrice());


        // TEST 2: Order class
        System.out.println("\nTEST 2: Order");

        Order order1 = new Order("Anna", burger, 2);

        System.out.println(order1.getCustomerName());
        System.out.println(order1.getItem().getName());
        System.out.println(order1.getQuantity());
        System.out.println(order1.calculateTotal());


        // TEST 3: CafeteriaOrderingSystem
        System.out.println("\nTEST 3: Cafeteria Ordering System");

        CafeteriaOrderingSystem cafeteria = new CafeteriaOrderingSystem();

        // Place orders
        Order order2 = new Order("Luka", pizza, 3);
        Order order3 = new Order("Maria", burger, 1);

        cafeteria.placeOrder(order1);
        cafeteria.placeOrder(order2);
        cafeteria.placeOrder(order3);

        // Test pending orders
        System.out.println("\nPending Orders:");
        cafeteria.displayPendingOrders();

        // Test order history
        System.out.println("\nOrder History:");
        cafeteria.displayOrderHistory();

        // Test processing orders (FIFO)
        System.out.println("\nProcessing Next Order:");

        Order processed = cafeteria.processNextOrder();

        System.out.println(processed.getCustomerName());

        // Check pending orders after processing
        System.out.println("\nRemaining Pending Orders:");
        cafeteria.displayPendingOrders();

        // Check that history still contains all orders
        System.out.println("\nFinal Order History:");
        cafeteria.displayOrderHistory();

    }
}

