import java.time.LocalDate;

public class Bill {
    private String id;
    private String orderId;
    private String customerId;
    private double amount;
    private String paymentMethod;
    private LocalDate date;

    public Bill(String id, String orderId, String customerId, double amount, String paymentMethod, LocalDate date) {
        this.id = id;
        this.orderId = orderId;
        this.customerId = customerId;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDate getDate() {
        return date;
    }

    public String toFileLine() {
        return String.join("|", id, orderId, customerId, String.valueOf(amount), paymentMethod, date.toString());
    }

    public static Bill fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 6) {
            return null;
        }
        try {
            return new Bill(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), parts[4], LocalDate.parse(parts[5]));
        } catch (Exception ex) {
            return null;
        }
    }

    @Override
    public String toString() {
        return id + " | order: " + orderId + " | customer: " + customerId + " | $"
                + String.format("%.2f", amount) + " | " + paymentMethod + " | " + date;
    }
}
