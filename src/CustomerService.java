import java.util.ArrayList;
import java.util.List;

public class CustomerService {
    private final String filePath;
    private final List<Customer> customers;

    public CustomerService(String filePath) {
        this.filePath = filePath;
        this.customers = new ArrayList<>();
        load();
    }

    private void load() {
        customers.clear();
        for (String line : FileStorage.readLines(filePath)) {
            Customer customer = Customer.fromFileLine(line);
            if (customer != null) {
                customers.add(customer);
            }
        }
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        for (Customer customer : customers) {
            lines.add(customer.toFileLine());
        }
        FileStorage.writeLines(filePath, lines);
    }

    public List<Customer> getAll() {
        return customers;
    }

    public Customer findById(String id) {
        for (Customer customer : customers) {
            if (customer.getId().equalsIgnoreCase(id)) {
                return customer;
            }
        }
        return null;
    }

    public boolean add(Customer customer) {
        if (findById(customer.getId()) != null) {
            return false;
        }
        customers.add(customer);
        save();
        return true;
    }

    public boolean update(Customer updated) {
        Customer existing = findById(updated.getId());
        if (existing == null) {
            return false;
        }
        existing.setName(updated.getName());
        existing.setPhone(updated.getPhone());
        existing.setEmail(updated.getEmail());
        save();
        return true;
    }

    public boolean delete(String id) {
        Customer existing = findById(id);
        if (existing == null) {
            return false;
        }
        customers.remove(existing);
        save();
        return true;
    }
}
