
public class MenuItem {

    private String name;
    private double price;

    /**
     * creates new menu item.
     *
     * @param name the name of the menu item
     * @param price the price of the menu item
     * @throws IllegalArgumentException if name - empty or  price - negative
     */
    public MenuItem(String name, double price) {
        if (name == null || name.trim().isEmpty() || price < 0) {
            throw new IllegalArgumentException("not a menu item.");
        }

        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }
  /**
     * gets price of the menu item.
     *
     * @return the menu item's price
     */

    public double getPrice() {
        return price;
    }

    public String toString() {
        return name + " - $" + String.format("%.2f", price);
    }
}
