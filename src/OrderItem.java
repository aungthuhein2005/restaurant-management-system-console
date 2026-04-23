public class OrderItem {
    private String menuItemId;
    private int quantity;
    private double unitPrice;

    public OrderItem(String menuItemId, int quantity, double unitPrice) {
        this.menuItemId = menuItemId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getMenuItemId() {
        return menuItemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public double getLineTotal() {
        return quantity * unitPrice;
    }

    public String toToken() {
        return menuItemId + ":" + quantity + ":" + unitPrice;
    }

    public static OrderItem fromToken(String token) {
        String[] parts = token.split(":", -1);
        if (parts.length != 3) {
            return null;
        }
        try {
            return new OrderItem(parts[0], Integer.parseInt(parts[1]), Double.parseDouble(parts[2]));
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
