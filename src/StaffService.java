import java.util.ArrayList;
import java.util.List;

public class StaffService {
    private final String filePath;
    private final List<Staff> staffList;

    public StaffService(String filePath) {
        this.filePath = filePath;
        this.staffList = new ArrayList<>();
        load();
    }

    private void load() {
        staffList.clear();
        for (String line : FileStorage.readLines(filePath)) {
            Staff staff = Staff.fromFileLine(line);
            if (staff != null) {
                staffList.add(staff);
            }
        }
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        for (Staff staff : staffList) {
            lines.add(staff.toFileLine());
        }
        FileStorage.writeLines(filePath, lines);
    }

    public List<Staff> getAll() {
        return staffList;
    }

    public Staff findById(String id) {
        for (Staff staff : staffList) {
            if (staff.getId().equalsIgnoreCase(id)) {
                return staff;
            }
        }
        return null;
    }

    public boolean add(Staff staff) {
        if (findById(staff.getId()) != null) {
            return false;
        }
        staffList.add(staff);
        save();
        return true;
    }

    public boolean update(Staff updated) {
        Staff existing = findById(updated.getId());
        if (existing == null) {
            return false;
        }
        existing.setName(updated.getName());
        existing.setRole(updated.getRole());
        existing.setSalary(updated.getSalary());
        existing.setCompletedOrders(updated.getCompletedOrders());
        save();
        return true;
    }

    public boolean delete(String id) {
        Staff existing = findById(id);
        if (existing == null) {
            return false;
        }
        staffList.remove(existing);
        save();
        return true;
    }

    public void incrementCompletedOrders(String staffId) {
        Staff staff = findById(staffId);
        if (staff != null) {
            staff.incrementCompletedOrders();
            save();
        }
    }
}
