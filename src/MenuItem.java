public class MenuItem {
    private String id;
    private String name;
    private String category;
    private double price;
    private int stock;

    public MenuItem(String id, String name, String category, double price, int stock) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String toFileLine() {
        return String.join("|", id, name, category, String.valueOf(price), String.valueOf(stock));
    }

    public static MenuItem fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 5) {
            return null;
        }
        try {
            return new MenuItem(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), Integer.parseInt(parts[4]));
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + category + " | $" + String.format("%.2f", price) + " | stock: " + stock;
    }
}
