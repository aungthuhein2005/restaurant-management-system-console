public class Staff {
    private String id;
    private String name;
    private String role;
    private double salary;
    private int completedOrders;

    public Staff(String id, String name, String role, double salary, int completedOrders) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.salary = salary;
        this.completedOrders = completedOrders;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public int getCompletedOrders() {
        return completedOrders;
    }

    public void setCompletedOrders(int completedOrders) {
        this.completedOrders = completedOrders;
    }

    public void incrementCompletedOrders() {
        this.completedOrders++;
    }

    public String toFileLine() {
        return String.join("|", id, name, role, String.valueOf(salary), String.valueOf(completedOrders));
    }

    public static Staff fromFileLine(String line) {
        String[] parts = line.split("\\|", -1);
        if (parts.length != 5) {
            return null;
        }
        try {
            return new Staff(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]), Integer.parseInt(parts[4]));
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    @Override
    public String toString() {
        return id + " | " + name + " | " + role + " | $" + String.format("%.2f", salary) + " | completed orders: " + completedOrders;
    }
}
