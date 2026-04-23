import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private final String filePath;
    private final List<Order> orders;
    private final CustomerService customerService;
    private final MenuService menuService;
    private final StaffService staffService;

    public OrderService(
            String filePath,
            CustomerService customerService,
            MenuService menuService,
            StaffService staffService) {
        this.filePath = filePath;
        this.customerService = customerService;
        this.menuService = menuService;
        this.staffService = staffService;
        this.orders = new ArrayList<>();
        load();
    }

    private void load() {
        orders.clear();
        for (String line : FileStorage.readLines(filePath)) {
            Order order = Order.fromFileLine(line);
            if (order != null) {
                orders.add(order);
            }
        }
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        for (Order order : orders) {
            lines.add(order.toFileLine());
        }
        FileStorage.writeLines(filePath, lines);
    }

    public List<Order> getAll() {
        return orders;
    }

    public Order findById(String id) {
        for (Order order : orders) {
            if (order.getId().equalsIgnoreCase(id)) {
                return order;
            }
        }
        return null;
    }

    public boolean add(Order order) {
        if (findById(order.getId()) != null) {
            return false;
        }
        if (customerService.findById(order.getCustomerId()) == null || staffService.findById(order.getStaffId()) == null) {
            return false;
        }
        if (!canConsume(order.getItems())) {
            return false;
        }

        consume(order.getItems());
        orders.add(order);
        save();
        return true;
    }

    public boolean update(Order updated) {
        Order existing = findById(updated.getId());
        if (existing == null) {
            return false;
        }
        if (customerService.findById(updated.getCustomerId()) == null || staffService.findById(updated.getStaffId()) == null) {
            return false;
        }

        restore(existing.getItems());
        if (!canConsume(updated.getItems())) {
            consume(existing.getItems());
            return false;
        }
        consume(updated.getItems());

        existing.setCustomerId(updated.getCustomerId());
        existing.setStaffId(updated.getStaffId());
        existing.setStatus(updated.getStatus());
        existing.setDate(updated.getDate());
        existing.setItems(updated.getItems());
        save();
        return true;
    }

    public boolean delete(String id) {
        Order existing = findById(id);
        if (existing == null) {
            return false;
        }
        restore(existing.getItems());
        orders.remove(existing);
        save();
        return true;
    }

    public boolean markCompleted(String orderId) {
        Order order = findById(orderId);
        if (order == null) {
            return false;
        }
        if (!"COMPLETED".equalsIgnoreCase(order.getStatus())) {
            order.setStatus("COMPLETED");
            staffService.incrementCompletedOrders(order.getStaffId());
            save();
        }
        return true;
    }

    public static Order buildOrder(
            String id,
            String customerId,
            String staffId,
            String status,
            List<OrderItem> items) {
        return new Order(id, customerId, staffId, status, LocalDate.now(), items);
    }

    private boolean canConsume(List<OrderItem> items) {
        for (OrderItem orderItem : items) {
            MenuItem menuItem = menuService.findById(orderItem.getMenuItemId());
            if (menuItem == null || orderItem.getQuantity() <= 0 || menuItem.getStock() < orderItem.getQuantity()) {
                return false;
            }
        }
        return true;
    }

    private void consume(List<OrderItem> items) {
        for (OrderItem orderItem : items) {
            MenuItem menuItem = menuService.findById(orderItem.getMenuItemId());
            if (menuItem != null) {
                menuItem.setStock(menuItem.getStock() - orderItem.getQuantity());
            }
        }
        menuService.saveData();
    }

    private void restore(List<OrderItem> items) {
        for (OrderItem orderItem : items) {
            MenuItem menuItem = menuService.findById(orderItem.getMenuItemId());
            if (menuItem != null) {
                menuItem.setStock(menuItem.getStock() + orderItem.getQuantity());
            }
        }
        menuService.saveData();
    }
}
