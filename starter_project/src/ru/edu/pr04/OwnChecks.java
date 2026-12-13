package ru.edu.pr04;

import java.util.Arrays;
import java.util.List;

public class OwnChecks {
    private static int failed = 0;

    public static void main(String[] args) {
        // каждая группа: входные строки | что должна вывести OrderApp.run (без первой строки-шапки)
        String[][] groups = {
            {
                "открытый набор sample.csv",
                "productId;name;price;quantity", "M01;Monitor 27;32990;2", "K01;Keyboard;4490;3", "M01;Monitor 27;32990;1", "X01;Broken;-100;1"
            },
            {
                "нижняя граница: количество 1 принимается, 0 отклоняется",
                "M01;Monitor 27;32990;1", "K01;Keyboard;4490;0"
            },
            {
                "верхняя граница: количество 25 принимается, 26 отклоняется",
                "M01;Monitor 27;32990;25", "K01;Keyboard;4490;26"
            },
            {
                "объединение повторов: 20 + 6 больше 25 и отклоняется, 20 + 5 проходит",
                "M01;Monitor 27;32990;20", "M01;Monitor 27;32990;6", "M01;Monitor 27;32990;5"
            },
            {
                "пустые и отсутствующие значения",
                "M01;;32990;2", ";Monitor 27;32990;2", "M01;Monitor 27;;2", "M01;Monitor 27;32990", "M01;Monitor 27;32990;2;extra"
            },
            {
                "значение неверного формата",
                "M01;Monitor 27;abc;2", "M01;Monitor 27;32990;2.5", "X01;Broken;-100;1", "Z01;Zero;0;1"
            },
            {
                "повтор товара: две строки объединяются в одну позицию",
                "K01;Keyboard;4490;3", "M01;Monitor 27;32990;2", "K01;Keyboard;4490;2"
            }
        };
        String[][] expected = {
            {
                "строка 2: добавлено: Monitor 27 x 2",
                "строка 3: добавлено: Keyboard x 3",
                "строка 4: товар уже был в заказе, количество объединено: Monitor 27 x 1",
                "строка 5: пропущено, product price must be positive (X01;Broken;-100;1)",
                "Позиций в заказе: 2",
                "M01 Monitor 27: 32990.0 x 3 = 98970.0",
                "K01 Keyboard: 4490.0 x 3 = 13470.0",
                "Итог: 112440.0",
                "Заказ подтверждён: CONFIRMED"
            },
            {
                "строка 1: добавлено: Monitor 27 x 1",
                "строка 2: пропущено, quantity must be from 1 to 25 (K01;Keyboard;4490;0)",
                "Позиций в заказе: 1",
                "M01 Monitor 27: 32990.0 x 1 = 32990.0",
                "Итог: 32990.0",
                "Заказ подтверждён: CONFIRMED"
            },
            {
                "строка 1: добавлено: Monitor 27 x 25",
                "строка 2: пропущено, quantity must be from 1 to 25 (K01;Keyboard;4490;26)",
                "Позиций в заказе: 1",
                "M01 Monitor 27: 32990.0 x 25 = 824750.0",
                "Итог: 824750.0",
                "Заказ подтверждён: CONFIRMED"
            },
            {
                "строка 1: добавлено: Monitor 27 x 20",
                "строка 2: пропущено, quantity must be from 1 to 25 (M01;Monitor 27;32990;6)",
                "строка 3: товар уже был в заказе, количество объединено: Monitor 27 x 5",
                "Позиций в заказе: 1",
                "M01 Monitor 27: 32990.0 x 25 = 824750.0",
                "Итог: 824750.0",
                "Заказ подтверждён: CONFIRMED"
            },
            {
                "строка 1: пропущено, product name is empty (M01;;32990;2)",
                "строка 2: пропущено, product id is empty (;Monitor 27;32990;2)",
                "строка 3: пропущено, цена \"\" не число (M01;Monitor 27;;2)",
                "строка 4: пропущено, нужно 4 поля, получено 3 (M01;Monitor 27;32990)",
                "строка 5: пропущено, нужно 4 поля, получено 5 (M01;Monitor 27;32990;2;extra)",
                "Позиций в заказе: 0",
                "Итог: 0.0",
                "Заказ не подтверждён: order is empty"
            },
            {
                "строка 1: пропущено, цена \"abc\" не число (M01;Monitor 27;abc;2)",
                "строка 2: пропущено, количество \"2.5\" не целое число (M01;Monitor 27;32990;2.5)",
                "строка 3: пропущено, product price must be positive (X01;Broken;-100;1)",
                "строка 4: пропущено, product price must be positive (Z01;Zero;0;1)",
                "Позиций в заказе: 0",
                "Итог: 0.0",
                "Заказ не подтверждён: order is empty"
            },
            {
                "строка 1: добавлено: Keyboard x 3",
                "строка 2: добавлено: Monitor 27 x 2",
                "строка 3: товар уже был в заказе, количество объединено: Keyboard x 2",
                "Позиций в заказе: 2",
                "K01 Keyboard: 4490.0 x 5 = 22450.0",
                "M01 Monitor 27: 32990.0 x 2 = 65980.0",
                "Итог: 88430.0",
                "Заказ подтверждён: CONFIRMED"
            }
        };
        for (int g = 0; g < groups.length; g++) {
            String[] lines = Arrays.copyOfRange(groups[g], 1, groups[g].length);
            List<String> out = Arrays.asList(OrderApp.run(Arrays.asList(lines)).split("\n"));
            List<String> actual = out.subList(1, out.size());
            List<String> want = Arrays.asList(expected[g]);
            System.out.println((actual.equals(want) ? "PASS " : "FAIL ") + groups[g][0]);
            for (String s : actual) {
                System.out.println("    " + s);
            }
            if (!actual.equals(want)) {
                failed++;
                System.out.println("    ожидалось: " + want);
            }
        }
        apiChecks();
        System.out.println(failed == 0 ? "OWN CHECKS: всё пройдено" : "OWN CHECKS: ошибок " + failed);
    }

    // проверки методов заказа напрямую
    private static void apiChecks() {
        System.out.println("--- методы заказа");
        Product monitor = new Product("M01", "Monitor 27", 32990);
        Product keyboard = new Product("K01", "Keyboard", 4490);

        Order order = new OrderService().createOrder(new Employee("E01", "Иванов Иван"));
        order.addProduct(monitor, 2);
        order.addProduct(keyboard, 3);
        check("итог считается по составу заказа: 79450.0", order.total() == 79450.0, String.valueOf(order.total()));
        order.removeProduct("K01");
        check("после removeProduct позиций 1 и итог 65980.0", order.getItems().size() == 1 && order.total() == 65980.0, String.valueOf(order.total()));
        try {
            order.removeProduct("K01");
            check("удаление товара, которого нет в заказе", false, "исключения не было");
        } catch (IllegalArgumentException e) {
            check("удаление товара, которого нет в заказе", "product is not in the order: K01".equals(e.getMessage()), e.getMessage());
        }

        Order empty = new OrderService().createOrder(new Employee("E01", "Иванов Иван"));
        try {
            empty.confirm();
            check("подтверждение пустого заказа", false, "исключения не было");
        } catch (IllegalStateException e) {
            check("подтверждение пустого заказа", "order is empty".equals(e.getMessage()), e.getMessage());
        }

        Order locked = new OrderService().createOrder(new Employee("E01", "Иванов Иван"));
        locked.addProduct(monitor, 2);
        new OrderService().confirm(locked);
        check("после подтверждения статус CONFIRMED", locked.getStatus() == OrderStatus.CONFIRMED, locked.getStatus().name());
        try {
            locked.addProduct(keyboard, 1);
            check("добавление после подтверждения запрещено", false, "исключения не было");
        } catch (IllegalStateException e) {
            check("добавление после подтверждения запрещено", "order is confirmed, changes are not allowed".equals(e.getMessage()), e.getMessage());
        }
        try {
            locked.removeProduct("M01");
            check("удаление после подтверждения запрещено", false, "исключения не было");
        } catch (IllegalStateException e) {
            check("удаление после подтверждения запрещено", "order is confirmed, changes are not allowed".equals(e.getMessage()), e.getMessage());
        }
        try {
            locked.confirm();
            check("повторное подтверждение запрещено", false, "исключения не было");
        } catch (IllegalStateException e) {
            check("повторное подтверждение запрещено", "order is confirmed, changes are not allowed".equals(e.getMessage()), e.getMessage());
        }
        try {
            locked.getItems().add(new OrderItem(keyboard, 1));
            check("список из getItems менять нельзя", false, "исключения не было");
        } catch (UnsupportedOperationException e) {
            check("список из getItems менять нельзя", true, e.getClass().getSimpleName());
        }

        try {
            new OrderItem(monitor, 26);
            check("позиция с количеством 26 не создаётся", false, "исключения не было");
        } catch (IllegalArgumentException e) {
            check("позиция с количеством 26 не создаётся", "quantity must be from 1 to 25".equals(e.getMessage()), e.getMessage());
        }
        try {
            order.addProduct(null, 1);
            check("товар null не добавляется", false, "исключения не было");
        } catch (NullPointerException e) {
            check("товар null не добавляется", "product".equals(e.getMessage()), e.getMessage());
        }
    }

    private static void check(String name, boolean ok, String fact) {
        if (ok) {
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name + " (получено: " + fact + ")");
        }
    }
}
