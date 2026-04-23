import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BillingService {
    private final String filePath;
    private final List<Bill> bills;
    private final OrderService orderService;

    public BillingService(String filePath, OrderService orderService) {
        this.filePath = filePath;
        this.orderService = orderService;
        this.bills = new ArrayList<>();
        load();
    }

    private void load() {
        bills.clear();
        for (String line : FileStorage.readLines(filePath)) {
            Bill bill = Bill.fromFileLine(line);
            if (bill != null) {
                bills.add(bill);
            }
        }
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        for (Bill bill : bills) {
            lines.add(bill.toFileLine());
        }
        FileStorage.writeLines(filePath, lines);
    }

    public List<Bill> getAll() {
        return bills;
    }

    public Bill findByOrderId(String orderId) {
        for (Bill bill : bills) {
            if (bill.getOrderId().equalsIgnoreCase(orderId)) {
                return bill;
            }
        }
        return null;
    }

    public Bill generateBill(String billId, String orderId, String paymentMethod) {
        if (findByOrderId(orderId) != null) {
            return null;
        }
        Order order = orderService.findById(orderId);
        if (order == null) {
            return null;
        }
        Bill bill = new Bill(
                billId,
                order.getId(),
                order.getCustomerId(),
                order.getTotal(),
                paymentMethod,
                LocalDate.now());
        bills.add(bill);
        save();
        return bill;
    }
}
