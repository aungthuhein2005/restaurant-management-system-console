import java.util.ArrayList;
import java.util.List;

public class MenuService {
    private final String filePath;
    private final List<MenuItem> menuItems;

    public MenuService(String filePath) {
        this.filePath = filePath;
        this.menuItems = new ArrayList<>();
        load();
    }

    private void load() {
        menuItems.clear();
        for (String line : FileStorage.readLines(filePath)) {
            MenuItem item = MenuItem.fromFileLine(line);
            if (item != null) {
                menuItems.add(item);
            }
        }
    }

    private void save() {
        List<String> lines = new ArrayList<>();
        for (MenuItem item : menuItems) {
            lines.add(item.toFileLine());
        }
        FileStorage.writeLines(filePath, lines);
    }

    public List<MenuItem> getAll() {
        return menuItems;
    }

    public MenuItem findById(String id) {
        for (MenuItem item : menuItems) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        return null;
    }

    public boolean add(MenuItem item) {
        if (findById(item.getId()) != null) {
            return false;
        }
        menuItems.add(item);
        save();
        return true;
    }

    public boolean update(MenuItem updated) {
        MenuItem existing = findById(updated.getId());
        if (existing == null) {
            return false;
        }
        existing.setName(updated.getName());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setStock(updated.getStock());
        save();
        return true;
    }

    public boolean delete(String id) {
        MenuItem existing = findById(id);
        if (existing == null) {
            return false;
        }
        menuItems.remove(existing);
        save();
        return true;
    }

    public void saveData() {
        save();
    }
}
