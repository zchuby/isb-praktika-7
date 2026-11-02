package ru.edu.pr04;
import java.util.*;
public class Order {
    private final Employee employee; private final List<OrderItem> items=new ArrayList<>(); private OrderStatus status=OrderStatus.DRAFT;
    public Order(Employee employee) { this.employee=Objects.requireNonNull(employee); }
    public void addProduct(Product product,int quantity) { /* TODO 5  объединить повтор */
        Objects.requireNonNull(product,"product");
        for (OrderItem item : items) {
            if (item.getProduct().getId().equals(product.getId())) { item.increase(quantity); return; }
        }
        items.add(new OrderItem(product,quantity));
    }
    public void removeProduct(String productId) { /* TODO 6 */
        for (int i=0;i<items.size();i++) {
            if (items.get(i).getProduct().getId().equals(productId)) { items.remove(i); return; }
        }
    }
    public double total() { /* TODO 7 */
        double sum=0;
        for (OrderItem item : items) { sum=sum+item.getLineTotal(); }
        return sum;
    }
    public void confirm() { /* TODO 8 */
        if (items.isEmpty()) throw new IllegalStateException("order is empty");
        if (status!=OrderStatus.DRAFT) throw new IllegalStateException("order is confirmed already");
        status=OrderStatus.CONFIRMED;
    }
    public List<OrderItem> getItems() { return List.copyOf(items); }
    public OrderStatus getStatus() { return status; }
}
