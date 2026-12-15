import java.util.Scanner;
import java.util.Queue;
import java.util.ArrayList;


public class CafeteriaOrderingSystem {

    private static Scanner input = new Scanner(System.in);
    private static OrderManager manager = new OrderManager();

    private static MenuItem[] menu = {
            new MenuItem("Pizza Slice", 4.50),
            new MenuItem("Burger", 5.00),
            new MenuItem("Sandwich", 4.00),
            new MenuItem("Salad", 3.50),
            new MenuItem("Fries", 2.00),
            new MenuItem("Fruit", 2.00),
            new MenuItem("Water", .50),
            new MenuItem("Soft Drink", 1.00)
    };

    public static void main(String[] args) {

        int choice;

        System.out.println("     CAFETERIA ORDER SYSTEM");

        do {
            System.out.println("\n1. View Menu");
            System.out.println("2. Place an Order");
            System.out.println("3. Process Next Order");
            System.out.println("4. View Pending Orders");
            System.out.println("5. View Order History");
            System.out.println("6. Exit");

            choice = readInt("\nEnter your choice: ");

            switch (choice) {

                case 1:
                    displayMenu();
                    break;

                case 2:
                    placeOrder();
                    break;

                case 3:
                    processOrder();
                    break;

                case 4:
                    displayPendingOrders();
                    break;

                case 5:
                    displayOrderHistory();
                    break;

                case 6:
                    System.out.println("Thank you for visiting!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 6);

        input.close();
    }

    
    public static void displayMenu() {

        System.out.println("\n---------- MENU ----------");

        for (int i = 0; i < menu.length; i++) {
            System.out.printf("%d. %s - $%.2f%n",
                    i + 1, menu[i].getName(), menu[i].getPrice());
        }
    }

    
    public static void placeOrder() {

        displayMenu();

        int itemChoice = readInt("\nEnter item number: ");

        if (itemChoice < 1 || itemChoice > menu.length) {
            System.out.println("Invalid menu choice.");
            return;
        }

        int quantity = readInt("Enter amount: ");

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        System.out.print("Enter customer name: ");
        String customer = input.nextLine().trim();

        if (customer.isEmpty()) {
            System.out.println("Customer name cannot be empty boi.");
            return;
        }

        Order order = new Order(
                customer,
                menu[itemChoice - 1],
                quantity
        );

        manager.placeOrder(order);

        System.out.println("\nOrder successfully placed!");
        System.out.println(order);
    }

    
    public static void processOrder() {

        Order completedOrder = manager.processOrder();

        if (completedOrder == null) {
            System.out.println("\nThere are no pending orders.");
        } else {
            System.out.println("\nProcessing order...:");
            System.out.println(completedOrder);
            System.out.println("Order completed!");
        }
    }

    
    public static void displayPendingOrders() {

        Queue<Order> pending = manager.getPendingOrders();

        if (pending.isEmpty()) {
            System.out.println("\nNo pending orders.");
            return;
        }

        System.out.println("\n------- PENDING ORDERS -------");

        int count = 1;

        for (Order order : pending) {
            System.out.println(count + ". " + order);
            count++;
        }
    }

    
    public static void displayOrderHistory() {

        ArrayList<Order> history = manager.getOrderHistory();

        if (history.isEmpty()) {
            System.out.println("\nNo orders have been made.");
            return;
        }

        System.out.println("\n------- ORDER HISTORY -------");

        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    
    private static int readInt(String message) {

        while (true) {
            System.out.print(message);

            String line = input.nextLine();

            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}


