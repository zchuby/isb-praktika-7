package ru.edu.pr04;

public class OrderService {
    public Order createOrder(Employee e) { return new Order(e); }

    // правила товара и количества проверяют конструктор Product и OrderItem
    public void addPosition(Order order, Product product, int quantity) {
        order.addProduct(product, quantity);
    }

    // проверки перед подтверждением: заказ не пустой, ещё черновик, количество в допустимых границах
    public void validateForConfirm(Order order) {
        if (order.getStatus() != OrderStatus.DRAFT) throw new IllegalStateException("order is already confirmed");
        if (order.getItems().isEmpty()) throw new IllegalStateException("order is empty");
        for (OrderItem item : order.getItems()) {
            if (item.getQuantity() < OrderItem.MIN_QUANTITY || item.getQuantity() > OrderItem.MAX_QUANTITY) {
                throw new IllegalStateException("quantity is out of range for product " + item.getProduct().getId());
            }
        }
    }

    public void confirm(Order order) {
        validateForConfirm(order);
        order.confirm();
    }
}
