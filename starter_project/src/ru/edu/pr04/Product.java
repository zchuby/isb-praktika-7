package ru.edu.pr04;
public class Product {
    private final String id; private final String name; private final double price;
    public Product(String id, String name, double price) {
        // id и название обязательны, цена строго положительная
        if (id==null || id.isBlank()) throw new IllegalArgumentException("product id is empty");
        if (name==null || name.isBlank()) throw new IllegalArgumentException("product name is empty");
        if (price<=0 || Double.isNaN(price)) throw new IllegalArgumentException("product price must be positive");
        this.id=id; this.name=name; this.price=price;
    }
    public String getId() { return id; } public String getName() { return name; } public double getPrice() { return price; }
}
