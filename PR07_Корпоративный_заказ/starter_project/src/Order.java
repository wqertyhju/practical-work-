import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String id;
    private final List<OrderItem> items;
    private boolean confirmed;

    public Order(String id) {
        if (id == null || id.trim().isEmpty()) throw new IllegalArgumentException("ID заказа не может быть пустым");
        this.id = id;
        this.items = new ArrayList<>();
        this.confirmed = false;
    }

    public String getId() { return id; }
    public boolean isConfirmed() { return confirmed; }

    public void addProduct(Product product, int quantity) {
        checkMutable();
        
        // Правило: один и тот же товар не должен появляться двумя строками
        for (OrderItem item : items) {
            if (item.getProduct().equals(product)) {
                item.addQuantity(quantity);
                return;
            }
        }
        
        items.add(new OrderItem(product, quantity));
    }

    public void removeProduct(Product product) {
        checkMutable();
        items.removeIf(item -> item.getProduct().equals(product));
    }

    public void confirm() {
        if (items.isEmpty()) {
            throw new IllegalStateException("Нельзя подтвердить пустой заказ");
        }
        this.confirmed = true;
    }

    private void checkMutable() {
        if (confirmed) {
            throw new IllegalStateException("Заказ уже подтвержден и не может быть изменен");
        }
    }

    // Итоговая стоимость вычисляется на лету, а не хранится в поле
    public double getTotalCost() {
        double sum = 0;
        for (OrderItem item : items) {
            sum += item.getCost();
        }
        return sum;
    }

    public List<OrderItem> getItems() {
        return new ArrayList<>(items); // защитная копия
    }
}