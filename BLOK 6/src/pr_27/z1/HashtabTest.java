package pr_27.z1;

public final class HashtabTest {
    private HashtabTest() { }

    public static void main(String[] args) {
        Hashtab<String> table = new Hashtab<>();
        for (int i = 0; i < 10; i++) {
            table.hashtabAdd("key" + i, "value" + i);
        }
        check(table.size() == 10, "Должно быть 10 записей");
        check("value4".equals(table.hashtabLookup("key4")), "Поиск по ключу");
        check(table.hashtabDelete("key4").equals("value4"), "Удаление существующего ключа");
        check(table.hashtabLookup("key4") == null, "Удалённый ключ не должен находиться");
        check(table.size() == 9, "Размер после удаления");
        check(table.hashtabDelete("missing") == null, "Удаление отсутствующего ключа");

        // Повторная инициализация должна полностью очистить словарь.
        table.hashtabInit();
        check(table.isEmpty(), "Инициализация должна очистить таблицу");

        // Проверка замены значения для существующего ключа.
        table.hashtabAdd("same", "first");
        table.hashtabAdd("same", "second");
        check(table.size() == 1, "Повторный ключ не создаёт вторую запись");
        check("second".equals(table.hashtabLookup("same")), "Значение по ключу должно обновиться");

        // Массовое добавление проверяет расширение таблицы и повторное хеширование.
        for (int i = 0; i < 100; i++) {
            table.hashtabAdd("resize-key-" + i, "resize-value-" + i);
        }
        check(table.size() == 101, "Все записи должны сохраниться после расширения");
        check("resize-value-77".equals(table.hashtabLookup("resize-key-77")),
                "Поиск должен работать после расширения таблицы");
        System.out.println("HashtabTest: все проверки пройдены.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
