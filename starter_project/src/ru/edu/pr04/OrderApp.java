package ru.edu.pr04;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class OrderApp {
    public static void main(String[] args) throws IOException {
        String file = args.length > 0 ? args[0] : "data/sample.csv";
        List<String> lines = Files.readAllLines(Path.of(file), StandardCharsets.UTF_8);
        System.out.print(run(lines));
    }

    // сценарий из Activity-диаграммы: прочитать позиции, посчитать итог, подтвердить заказ
    static String run(List<String> lines) {
        OrderService service = new OrderService();
        Order order = service.createOrder(new Employee("E01", "Иванов Иван"));
        StringBuilder text = new StringBuilder("Заказ для сотрудника E01 Иванов Иван\n");
        for (int n = 0; n < lines.size(); n++) {
            String line = lines.get(n).trim();
            if (line.isEmpty() || (n == 0 && line.toLowerCase().startsWith("productid"))) {
                continue;   // пустые строки и шапку не читаем
            }
            try {
                String[] p = parseLine(line);
                Product product = new Product(p[0], p[1], parsePrice(p[2]));
                int quantity = parseQuantity(p[3]);
                boolean existed = order.contains(product.getId());
                service.addPosition(order, product, quantity);
                text.append("строка ").append(n + 1).append(": ");
                text.append(existed ? "товар уже был в заказе, количество объединено: " : "добавлено: ");
                text.append(product.getName()).append(" x ").append(quantity).append("\n");
            } catch (IllegalArgumentException | NullPointerException e) {
                text.append("строка ").append(n + 1).append(": пропущено, ").append(e.getMessage());
                text.append(" (").append(line).append(")\n");
            }
        }
        text.append("Позиций в заказе: ").append(order.getItems().size()).append("\n");
        for (OrderItem item : order.getItems()) {
            text.append(item.getProduct().getId()).append(" ").append(item.getProduct().getName());
            text.append(": ").append(item.getProduct().getPrice()).append(" x ").append(item.getQuantity());
            text.append(" = ").append(item.getLineTotal()).append("\n");
        }
        text.append("Итог: ").append(order.total()).append("\n");
        try {
            service.confirm(order);
            text.append("Заказ подтверждён: ").append(order.getStatus());
        } catch (IllegalStateException e) {
            text.append("Заказ не подтверждён: ").append(e.getMessage());
        }
        return text.toString();
    }

    // строка вида "M01;Monitor 27;32990;2"
    static String[] parseLine(String line) {
        String[] parts = line.split(";", -1);
        if (parts.length != 4) throw new IllegalArgumentException("нужно 4 поля, получено " + parts.length);
        for (int i = 0; i < parts.length; i++) {
            parts[i] = parts[i].trim();
        }
        return parts;
    }

    static double parsePrice(String value) {
        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("цена \"" + value + "\" не число");
        }
    }

    static int parseQuantity(String value) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("количество \"" + value + "\" не целое число");
        }
    }
}
