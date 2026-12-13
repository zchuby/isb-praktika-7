package ru.edu.pr04;
import java.util.*;
public class Order {
    private final Employee employee; private final List<OrderItem> items=new ArrayList<>(); private OrderStatus status=OrderStatus.DRAFT;
    public Order(Employee employee) { this.employee=Objects.requireNonNull(employee); }
    public void addProduct(Product product,int quantity) {
        // повторный товар не создаёт новую строку, его количество прибавляется к уже добавленной позиции
        Objects.requireNonNull(product,"product");
        checkDraft();
        for (OrderItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) { item.increase(quantity); return; }
        }
        items.add(new OrderItem(product,quantity));
    }
    public void removeProduct(String productId) {
        checkDraft();
        for (int i=0;i<items.size();i++) {
            if (items.get(i).getProduct().getId().equals(productId)) { items.remove(i); return; }
        }
        throw new IllegalArgumentException("product is not in the order: "+productId);
    }
    public boolean contains(String productId) {
        for (OrderItem item : items) {
            if (item.getProduct().getId().equals(productId)) return true;
        }
        return false;
    }
    // итог всегда считается по текущему составу заказа, отдельного поля для него нет
    public double total() {
        double sum=0;
        for (OrderItem item : items) { sum=sum+item.getLineTotal(); }
        return sum;
    }
    public void confirm() {
        checkDraft();
        if (items.isEmpty()) throw new IllegalStateException("order is empty");
        status=OrderStatus.CONFIRMED;
    }
    // после подтверждения заказ менять нельзя
    private void checkDraft() { if (status!=OrderStatus.DRAFT) throw new IllegalStateException("order is confirmed, changes are not allowed"); }
    public List<OrderItem> getItems() { return List.copyOf(items); }
    public OrderStatus getStatus() { return status; }
}
