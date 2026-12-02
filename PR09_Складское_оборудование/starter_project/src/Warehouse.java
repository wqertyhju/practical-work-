import java.util.*;

public class Warehouse {
    private final Map<String, StockItem> items = new HashMap<>();
    private final List<StockMovement> movements = new ArrayList<>();

    public void addItem(StockItem item) {
        if (items.containsKey(item.getCode())) {
            throw new IllegalArgumentException("Позиция с таким кодом уже существует");
        }
        items.put(item.getCode(), item);
    }

    public void receive(String code, int quantity) {
        StockItem item = items.get(code);
        if (item == null) throw new IllegalArgumentException("Позиция не найдена");
        item.increase(quantity);
        movements.add(new StockMovement(code, MovementType.RECEIVE, quantity));
    }

    public void issue(String code, int quantity) {
        StockItem item = items.get(code);
        if (item == null) throw new IllegalArgumentException("Позиция не найдена");
        item.decrease(quantity);
        movements.add(new StockMovement(code, MovementType.ISSUE, quantity));
    }

    public List<StockItem> findByCategory(Category category) {
        List<StockItem> result = new ArrayList<>();
        for (StockItem item : items.values()) {
            if (item.getCategory() == category) result.add(item);
        }
        return result; // Новый список, не влияет на внутреннее состояние
    }

    public Map<Category, Integer> totalsByCategory() {
        Map<Category, Integer> totals = new HashMap<>();
        for (StockItem item : items.values()) {
            totals.put(item.getCategory(), totals.getOrDefault(item.getCategory(), 0) + item.getQuantity());
        }
        return totals;
    }

    public Set<Category> uniqueCategories() {
        Set<Category> result = new HashSet<>();
        for (StockItem item : items.values()) {
            result.add(item.getCategory());
        }
        return result;
    }

    public List<StockMovement> getMovements() {
        return new ArrayList<>(movements);
    }
}