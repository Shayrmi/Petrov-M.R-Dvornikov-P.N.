package pr_28.z2;

import java.util.HashMap;

/**
 * Точка входа задания 2. По условию PDF программа не должна выводить текст
 * и не должна читать данные с клавиатуры. Проверки выполняются молча.
 */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        HashMap<String, String> people = PeopleMap.createMap();
        require(people.size() == 10, "В карте должно быть ровно 10 записей");
        require(PeopleMap.getSameFirstNameCount(people) == 9,
                "В демонстрационных данных должно быть 9 людей с повторяющимися именами");
        require(PeopleMap.getSameLastNameCount(people) == 0,
                "Map с фамилией в качестве ключа не допускает повторяющиеся ключи");
    }

    private static void require(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
