import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private String id;
    private String customerId;
    private String staffId;
    private String status;
    private LocalDate date;
    private List<OrderItem> items;

    public Order(String id, String customerId, String staffId, String status, LocalDate date, List<OrderItem> items) {
        this.id = id;
        this.customerId = customerId;
        this.staffId = staffId;
        this.status = status;
        this.date = date;
        this.items = items;
    }

    public String getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public double getTotal() {
        double total = 0;
        for (OrderItem item : items) {
            total += item.getLineTotal();
        }
        return total;
    }

    public String toFileLine() {
        List<String> tokens = new ArrayList<>();
        for (OrderItem item : items) {
            tokens.add(item.toToken());
        }
        String itemsToken = String.join(";", tokens);
        return String.join("|", id, customerId, staffId, status, date.toString(), itemsToken, String.valueOf(getTotal()));
    }

    public static Order fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length < 6) {
            return null;
        }
        List<OrderItem> items = new ArrayList<>();
        if (!parts[5].trim().isEmpty()) {
            String[] itemTokens = parts[5].split(";");
            for (String token : itemTokens) {
                OrderItem item = OrderItem.fromToken(token);
                if (item != null) {
                    items.add(item);
                }
            }
        }
        return new Order(parts[0], parts[1], parts[2], parts[3], LocalDate.parse(parts[4]), items);
    }

    @Override
    public String toString() {
        return id + " | customer: " + customerId + " | staff: " + staffId + " | " + status + " | "
                + date + " | total: $" + String.format("%.2f", getTotal());
    }
}
