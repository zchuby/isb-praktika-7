# Практическая работа 4

Первое полноценное ООП-приложение  Корпоративный заказ оборудования

Исходный проект намеренно неполный. TODO обозначают места, которые необходимо завершить. До начала работы прочитайте задание и диаграммы. Не исправляйте код случайным подбором до прохождения SelfCheck.

Сборка без Maven

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out ru.edu.pr04.SelfCheck
```

Для практической работы 11 дополнительно предусмотрена структура Maven и JUnit.

## Что сделано

- Достроены конструкторы Product и OrderItem, поля с проверками.
- addProduct объединяет повторный товар, removeProduct удаляет позицию по id, total считается по составу заказа.
- После confirm заказ нельзя менять (add и remove бросают исключение, getItems отдаёт неизменяемую копию).
- Вариант 4: максимальное количество в позиции 25, константа OrderItem.MAX_QUANTITY.
- Добавлены OrderApp (сценарий по Activity-диаграмме) и OwnChecks: sample.csv и свои граничные проверки.
- Обновлённые диаграммы лежат рядом с папкой проекта: activity.png и class.png.

Свои проверки

```bash
java -cp out ru.edu.pr04.OwnChecks
```

Сценарий по файлу с позициями (по умолчанию data/sample.csv)

```bash
java -cp out ru.edu.pr04.OrderApp
java -cp out ru.edu.pr04.OrderApp data/другой_файл.csv
```

Про решения в коде написано в DECISIONS.md, вывод проверок — в CHECKS.md.
