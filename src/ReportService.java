import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportService {
    private final String reportsDirectory;
    private final BillingService billingService;
    private final OrderService orderService;
    private final CustomerService customerService;
    private final StaffService staffService;
    private final MenuService menuService;

    public ReportService(
            String reportsDirectory,
            BillingService billingService,
            OrderService orderService,
            CustomerService customerService,
            StaffService staffService,
            MenuService menuService) {
        this.reportsDirectory = reportsDirectory;
        this.billingService = billingService;
        this.orderService = orderService;
        this.customerService = customerService;
        this.staffService = staffService;
        this.menuService = menuService;
    }

    public String generateDailySalesReport() {
        LocalDate today = LocalDate.now();
        List<String> lines = new ArrayList<>();
        lines.add("Daily Sales Report - " + today);
        lines.add("--------------------------------");

        double total = 0;
        int count = 0;
        for (Bill bill : billingService.getAll()) {
            if (today.equals(bill.getDate())) {
                lines.add(bill.toString());
                total += bill.getAmount();
                count++;
            }
        }
        lines.add("--------------------------------");
        lines.add("Total bills: " + count);
        lines.add("Total sales: $" + String.format("%.2f", total));

        String path = reportsDirectory + "/daily_sales_" + today + ".txt";
        FileStorage.writeLines(path, lines);
        return path;
    }

    public String generateCustomerActivityReport() {
        LocalDate today = LocalDate.now();
        Map<String, Integer> orderCounts = new HashMap<>();
        for (Order order : orderService.getAll()) {
            orderCounts.put(order.getCustomerId(), orderCounts.getOrDefault(order.getCustomerId(), 0) + 1);
        }

        List<String> lines = new ArrayList<>();
        lines.add("Customer Activity Report - " + today);
        lines.add("--------------------------------");
        for (Customer customer : customerService.getAll()) {
            int orders = orderCounts.getOrDefault(customer.getId(), 0);
            lines.add(customer.getId() + " | " + customer.getName() + " | orders: " + orders);
        }

        String path = reportsDirectory + "/customer_activity_" + today + ".txt";
        FileStorage.writeLines(path, lines);
        return path;
    }

    public String generateStaffPerformanceReport() {
        LocalDate today = LocalDate.now();
        List<String> lines = new ArrayList<>();
        lines.add("Staff Performance Report - " + today);
        lines.add("--------------------------------");
        for (Staff staff : staffService.getAll()) {
            lines.add(staff.getId() + " | " + staff.getName() + " | role: " + staff.getRole()
                    + " | completed orders: " + staff.getCompletedOrders());
        }

        String path = reportsDirectory + "/staff_performance_" + today + ".txt";
        FileStorage.writeLines(path, lines);
        return path;
    }

    public String generateMenuUsageReport() {
        LocalDate today = LocalDate.now();
        Map<String, Integer> usage = new HashMap<>();
        for (Order order : orderService.getAll()) {
            for (OrderItem item : order.getItems()) {
                usage.put(item.getMenuItemId(), usage.getOrDefault(item.getMenuItemId(), 0) + item.getQuantity());
            }
        }

        List<String> lines = new ArrayList<>();
        lines.add("Inventory/Menu Usage Report - " + today);
        lines.add("--------------------------------");
        for (MenuItem item : menuService.getAll()) {
            int used = usage.getOrDefault(item.getId(), 0);
            lines.add(item.getId() + " | " + item.getName() + " | used: " + used + " | current stock: " + item.getStock());
        }

        String path = reportsDirectory + "/menu_usage_" + today + ".txt";
        FileStorage.writeLines(path, lines);
        return path;
    }
}
