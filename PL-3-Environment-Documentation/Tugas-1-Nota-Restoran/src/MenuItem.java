/**
 * Merepresentasikan item menu makanan atau minuman di restoran.
 */
public class MenuItem {
    private final String code;
    private final String name;
    private final String category;
    private final double price;

    public MenuItem(String code, String name, String category, double price) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }
}
