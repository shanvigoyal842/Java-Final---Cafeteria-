/**
 *an order placed by a customer.
 * has the customer's name, item ordered, and quantity.
 */

public class Order {

    private String customerName;
    private MenuItem item;
    private int quantity;
    
   /**
     * @param customerName the name of the customer
     * @param item the menu item being ordered
     * @param quantity the number of items ordered
     */

    public Order(String customerName, MenuItem item, int quantity) {
        if (customerName == null || customerName.trim().isEmpty()
                || item == null || quantity <= 0) {
            throw new IllegalArgumentException("Invalid order.");
        }

        this.customerName = customerName;
        this.item = item;
        this.quantity = quantity;
    }


    public String getCustomerName() {
        return customerName;
    }

    public MenuItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }
 /**
     * calc the total cost of the order.
     *
     * @return the item's price x the quantity
     */
    public double calculateTotal() {
        return item.getPrice() * quantity;
    }

    public String toString() {
        return customerName + " ordered " + quantity + " "
                + item.getName() + " ($"
                + String.format("%.2f", calculateTotal()) + ")";
    }
}
