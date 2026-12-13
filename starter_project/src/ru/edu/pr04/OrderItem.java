package ru.edu.pr04;
public class OrderItem {
    // вариант 4: максимальное количество в одной позиции 25
    public static final int MIN_QUANTITY = 1;
    public static final int MAX_QUANTITY = 25;
    private final Product product; private int quantity;
    public OrderItem(Product product,int quantity) { this.product=java.util.Objects.requireNonNull(product,"product"); setQuantity(quantity); }
    private void setQuantity(int quantity) {
        if (quantity<MIN_QUANTITY || quantity>MAX_QUANTITY) throw new IllegalArgumentException("quantity must be from "+MIN_QUANTITY+" to "+MAX_QUANTITY);
        this.quantity=quantity;
    }
    // без public: позицию меняет только заказ, внешний код через getItems её не изменит
    void increase(int delta) {
        if (delta<MIN_QUANTITY) throw new IllegalArgumentException("quantity to add must be positive");
        setQuantity(this.quantity+delta);
    }
    public Product getProduct() { return product; } public int getQuantity() { return quantity; }
    public double getLineTotal() { return product.getPrice()*quantity; }
}
