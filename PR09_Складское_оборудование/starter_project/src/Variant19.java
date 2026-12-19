public class Variant19 {
    // Часть А варианта 19: минимальный остаток, при котором позиция считается дефицитной
    public static final int MIN_STOCK = 19;

    // Часть Б варианта 19: позиция дефицитна, если остаток меньше MIN_STOCK
    public static boolean isLowStock(int quantity) {
        return quantity < MIN_STOCK;
    }
}