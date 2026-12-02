public class OrderItem {
    private final Product product;
    private int quantity;

    public OrderItem(Product product, int quantity) {
        if (product == null) throw new IllegalArgumentException("Товар не может быть null");
        if (quantity < 1 || quantity > 100) {
            throw new IllegalArgumentException("Количество должно быть в диапазоне от 1 до 100");
        }
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }

    public void addQuantity(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Добавляемое количество должно быть > 0");
        int newQuantity = this.quantity + amount;
        if (newQuantity > 100) {
            throw new IllegalArgumentException("Суммарное количество не может превышать 100");
        }
        this.quantity = newQuantity;
    }

    public double getCost() {
        return product.getPrice() * quantity;
    }
}