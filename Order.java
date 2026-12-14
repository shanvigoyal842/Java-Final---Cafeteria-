public class Order {

    private String customerName;
    private MenuItem item;
    private int quantity;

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

    public double calculateTotal() {
        return item.getPrice() * quantity;
    }

    public String toString() {
        return customerName + " ordered " + quantity + " "
                + item.getName() + " ($"
                + String.format("%.2f", calculateTotal()) + ")";
    }
}
