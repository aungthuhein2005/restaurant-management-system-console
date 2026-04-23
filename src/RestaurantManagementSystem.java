import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RestaurantManagementSystem {
    private final Scanner scanner;
    private final InputHelper input;

    private final CustomerService customerService;
    private final MenuService menuService;
    private final StaffService staffService;
    private final OrderService orderService;
    private final BillingService billingService;
    private final ReportService reportService;

    public RestaurantManagementSystem() {
        this.scanner = new Scanner(System.in);
        this.input = new InputHelper(scanner);

        this.customerService = new CustomerService("data/customers.txt");
        this.menuService = new MenuService("data/menu_items.txt");
        this.staffService = new StaffService("data/staff.txt");
        this.orderService = new OrderService("data/orders.txt", customerService, menuService, staffService);
        this.billingService = new BillingService("data/bills.txt", orderService);
        this.reportService = new ReportService(
                "reports",
                billingService,
                orderService,
                customerService,
                staffService,
                menuService);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== Restaurant Management System ===");
            System.out.println("1. Customer Management");
            System.out.println("2. Menu Management");
            System.out.println("3. Staff Management");
            System.out.println("4. Order Management");
            System.out.println("5. Billing");
            System.out.println("6. Reports");
            System.out.println("0. Exit");

            int choice = input.readInt("Choose option: ");
            switch (choice) {
                case 1:
                    customerMenu();
                    break;
                case 2:
                    menuManagementMenu();
                    break;
                case 3:
                    staffMenu();
                    break;
                case 4:
                    orderMenu();
                    break;
                case 5:
                    billingMenu();
                    break;
                case 6:
                    reportsMenu();
                    break;
                case 0:
                    System.out.println("Exiting system.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void customerMenu() {
        while (true) {
            System.out.println("\n--- Customer Management ---");
            System.out.println("1. Add Customer");
            System.out.println("2. View Customers");
            System.out.println("3. Update Customer");
            System.out.println("4. Delete Customer");
            System.out.println("0. Back");

            int choice = input.readInt("Choose option: ");
            switch (choice) {
                case 1:
                    Customer customer = new Customer(
                            input.readNonEmpty("Customer ID: "),
                            input.readNonEmpty("Name: "),
                            input.readNonEmpty("Phone: "),
                            input.readNonEmpty("Email: "));
                    System.out.println(customerService.add(customer) ? "Customer added." : "Customer ID already exists.");
                    break;
                case 2:
                    printList(customerService.getAll(), "No customers found.");
                    break;
                case 3:
                    Customer updatedCustomer = new Customer(
                            input.readNonEmpty("Customer ID to update: "),
                            input.readNonEmpty("New name: "),
                            input.readNonEmpty("New phone: "),
                            input.readNonEmpty("New email: "));
                    System.out.println(customerService.update(updatedCustomer) ? "Customer updated." : "Customer not found.");
                    break;
                case 4:
                    System.out.println(customerService.delete(input.readNonEmpty("Customer ID to delete: "))
                            ? "Customer deleted."
                            : "Customer not found.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void menuManagementMenu() {
        while (true) {
            System.out.println("\n--- Menu Management ---");
            System.out.println("1. Add Menu Item");
            System.out.println("2. View Menu Items");
            System.out.println("3. Update Menu Item");
            System.out.println("4. Delete Menu Item");
            System.out.println("0. Back");

            int choice = input.readInt("Choose option: ");
            switch (choice) {
                case 1:
                    MenuItem item = new MenuItem(
                            input.readNonEmpty("Item ID: "),
                            input.readNonEmpty("Item name: "),
                            input.readNonEmpty("Category: "),
                            input.readDouble("Price: "),
                            input.readInt("Stock: "));
                    System.out.println(menuService.add(item) ? "Menu item added." : "Menu item ID already exists.");
                    break;
                case 2:
                    printList(menuService.getAll(), "No menu items found.");
                    break;
                case 3:
                    MenuItem updated = new MenuItem(
                            input.readNonEmpty("Item ID to update: "),
                            input.readNonEmpty("New item name: "),
                            input.readNonEmpty("New category: "),
                            input.readDouble("New price: "),
                            input.readInt("New stock: "));
                    System.out.println(menuService.update(updated) ? "Menu item updated." : "Menu item not found.");
                    break;
                case 4:
                    System.out.println(menuService.delete(input.readNonEmpty("Item ID to delete: "))
                            ? "Menu item deleted."
                            : "Menu item not found.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void staffMenu() {
        while (true) {
            System.out.println("\n--- Staff Management ---");
            System.out.println("1. Add Staff");
            System.out.println("2. View Staff");
            System.out.println("3. Update Staff");
            System.out.println("4. Delete Staff");
            System.out.println("0. Back");

            int choice = input.readInt("Choose option: ");
            switch (choice) {
                case 1:
                    Staff staff = new Staff(
                            input.readNonEmpty("Staff ID: "),
                            input.readNonEmpty("Name: "),
                            input.readNonEmpty("Role: "),
                            input.readDouble("Salary: "),
                            0);
                    System.out.println(staffService.add(staff) ? "Staff added." : "Staff ID already exists.");
                    break;
                case 2:
                    printList(staffService.getAll(), "No staff found.");
                    break;
                case 3:
                    Staff updatedStaff = new Staff(
                            input.readNonEmpty("Staff ID to update: "),
                            input.readNonEmpty("New name: "),
                            input.readNonEmpty("New role: "),
                            input.readDouble("New salary: "),
                            input.readInt("Completed orders: "));
                    System.out.println(staffService.update(updatedStaff) ? "Staff updated." : "Staff not found.");
                    break;
                case 4:
                    System.out.println(staffService.delete(input.readNonEmpty("Staff ID to delete: "))
                            ? "Staff deleted."
                            : "Staff not found.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void orderMenu() {
        while (true) {
            System.out.println("\n--- Order Management ---");
            System.out.println("1. Add Order");
            System.out.println("2. View Orders");
            System.out.println("3. Update Order");
            System.out.println("4. Delete Order");
            System.out.println("5. Mark Order Completed");
            System.out.println("0. Back");

            int choice = input.readInt("Choose option: ");
            switch (choice) {
                case 1:
                    addOrderFlow();
                    break;
                case 2:
                    printList(orderService.getAll(), "No orders found.");
                    break;
                case 3:
                    updateOrderFlow();
                    break;
                case 4:
                    System.out.println(orderService.delete(input.readNonEmpty("Order ID to delete: "))
                            ? "Order deleted."
                            : "Order not found.");
                    break;
                case 5:
                    System.out.println(orderService.markCompleted(input.readNonEmpty("Order ID to mark completed: "))
                            ? "Order marked completed."
                            : "Order not found.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void addOrderFlow() {
        String id = input.readNonEmpty("Order ID: ");
        String customerId = input.readNonEmpty("Customer ID: ");
        String staffId = input.readNonEmpty("Staff ID: ");
        List<OrderItem> items = readOrderItems();
        Order order = OrderService.buildOrder(id, customerId, staffId, "PENDING", items);
        System.out.println(orderService.add(order)
                ? "Order added."
                : "Unable to add order. Check IDs, stock, and duplicate order ID.");
    }

    private void updateOrderFlow() {
        String id = input.readNonEmpty("Order ID to update: ");
        String customerId = input.readNonEmpty("New Customer ID: ");
        String staffId = input.readNonEmpty("New Staff ID: ");
        String status = input.readNonEmpty("Status (PENDING/COMPLETED/CANCELLED): ").toUpperCase();
        List<OrderItem> items = readOrderItems();
        Order updatedOrder = OrderService.buildOrder(id, customerId, staffId, status, items);
        System.out.println(orderService.update(updatedOrder)
                ? "Order updated."
                : "Unable to update order. Check IDs and stock.");
    }

    private List<OrderItem> readOrderItems() {
        List<OrderItem> items = new ArrayList<>();
        while (true) {
            String menuItemId = input.readNonEmpty("Menu Item ID: ");
            MenuItem menuItem = menuService.findById(menuItemId);
            if (menuItem == null) {
                System.out.println("Menu item not found.");
                continue;
            }
            int quantity = input.readInt("Quantity: ");
            if (quantity <= 0) {
                System.out.println("Quantity must be greater than zero.");
                continue;
            }

            items.add(new OrderItem(menuItem.getId(), quantity, menuItem.getPrice()));
            String more = input.readNonEmpty("Add another item? (y/n): ");
            if (!"y".equalsIgnoreCase(more)) {
                break;
            }
        }
        return items;
    }

    private void billingMenu() {
        while (true) {
            System.out.println("\n--- Billing ---");
            System.out.println("1. Generate Bill");
            System.out.println("2. View Past Bills");
            System.out.println("0. Back");

            int choice = input.readInt("Choose option: ");
            switch (choice) {
                case 1:
                    String billId = input.readNonEmpty("Bill ID: ");
                    String orderId = input.readNonEmpty("Order ID: ");
                    String method = input.readNonEmpty("Payment Method: ");
                    Bill bill = billingService.generateBill(billId, orderId, method);
                    if (bill == null) {
                        System.out.println("Could not generate bill. Check bill/order ID.");
                    } else {
                        System.out.println("Bill generated: " + bill);
                    }
                    break;
                case 2:
                    printList(billingService.getAll(), "No bills found.");
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void reportsMenu() {
        while (true) {
            System.out.println("\n--- Reports ---");
            System.out.println("1. Daily Sales Report");
            System.out.println("2. Customer Activity Report");
            System.out.println("3. Staff Performance Report");
            System.out.println("4. Inventory/Menu Usage Report");
            System.out.println("0. Back");

            int choice = input.readInt("Choose option: ");
            String outputPath = null;
            switch (choice) {
                case 1:
                    outputPath = reportService.generateDailySalesReport();
                    break;
                case 2:
                    outputPath = reportService.generateCustomerActivityReport();
                    break;
                case 3:
                    outputPath = reportService.generateStaffPerformanceReport();
                    break;
                case 4:
                    outputPath = reportService.generateMenuUsageReport();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Invalid option.");
            }
            if (outputPath != null) {
                System.out.println("Report generated: " + outputPath);
            }
        }
    }

    private <T> void printList(List<T> items, String emptyMessage) {
        if (items.isEmpty()) {
            System.out.println(emptyMessage);
            return;
        }
        for (T item : items) {
            System.out.println(item);
        }
    }
}
