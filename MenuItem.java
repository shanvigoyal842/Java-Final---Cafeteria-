
public class MenuItem {

    private String name;
    private double price;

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


    public double getPrice() {
        return price;
    }

    public String toString() {
        return name + " - $" + String.format("%.2f", price);
    }
}
