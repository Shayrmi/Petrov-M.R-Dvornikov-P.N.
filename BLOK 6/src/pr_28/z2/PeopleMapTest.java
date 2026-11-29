package pr_28.z2;

import java.util.HashMap;

/** Автоматические проверки задания 2; при успехе ничего не выводит. */
public final class PeopleMapTest {
    private PeopleMapTest() { }

    public static void main(String[] args) {
        HashMap<String, String> map = PeopleMap.createMap();
        check(map.size() == 10, "Ожидалось 10 записей");
        check(PeopleMap.getSameFirstNameCount(map) == 9, "Подсчёт повторяющихся имён");
        check(PeopleMap.getSameLastNameCount(map) == 0, "Ключи Map уникальны");

        HashMap<String, String> custom = new HashMap<>();
        custom.put("Смирнов", "Иван");
        custom.put("Петров", "Иван");
        custom.put("Иванов", "Олег");
        check(PeopleMap.getSameFirstNameCount(custom) == 2,
                "Два человека должны иметь повторяющееся имя");
        check(PeopleMap.getSameLastNameCount(java.util.Arrays.asList(
                "Иванов", "Петров", "Иванов", "Сидоров", "Петров")) == 4,
                "Отдельный список фамилий позволяет корректно посчитать однофамильцев");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
