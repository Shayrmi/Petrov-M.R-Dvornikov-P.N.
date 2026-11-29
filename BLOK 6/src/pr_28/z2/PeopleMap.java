package pr_28.z2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Решение задания 2 практической работы № 28. */
public final class PeopleMap {
    private PeopleMap() { }

    /**
     * Создаёт HashMap из десяти пар (фамилия, имя).
     * Фамилия выступает ключом, имя — значением.
     */
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people = new HashMap<>();
        people.put("Иванов", "Анна");
        people.put("Петров", "Иван");
        people.put("Сидоров", "Анна");
        people.put("Смирнов", "Пётр");
        people.put("Волков", "Иван");
        people.put("Фёдоров", "Мария");
        people.put("Козлов", "Мария");
        people.put("Новиков", "Алексей");
        people.put("Павлов", "Алексей");
        people.put("Лебедев", "Анна");
        return people;
    }

    /**
     * Возвращает количество людей, чьё имя встречается более одного раза.
     * Например, если имя носят три человека, в результат входят все трое.
     */
    public static int getSameFirstNameCount(Map<String, String> people) {
        Map<String, Integer> frequencies = new HashMap<>();
        for (String firstName : people.values()) {
            frequencies.merge(firstName, 1, Integer::sum);
        }

        int peopleWithRepeatedFirstName = 0;
        for (String firstName : people.values()) {
            if (frequencies.get(firstName) > 1) {
                peopleWithRepeatedFirstName++;
            }
        }
        return peopleWithRepeatedFirstName;
    }

    /**
     * Возвращает число людей с повторяющейся фамилией в переданном Map.
     * Важно: при схеме Map<фамилия, имя> ключи уникальны, поэтому одна
     * HashMap не может хранить двух разных людей с одинаковой фамилией.
     * Метод оставлен в соответствии с сигнатурой задания и для такой
     * структуры закономерно возвращает 0. Для подсчёта однофамильцев
     * нужно хранить список Person или использовать уникальный ID как ключ.
     */
    public static int getSameLastNameCount(Map<String, String> people) {
        Set<String> uniqueLastNames = new HashSet<>(people.keySet());
        return people.size() - uniqueLastNames.size();
    }

    /**
     * Практический вариант подсчёта однофамильцев, когда фамилии хранятся
     * отдельно от Map в списке: возвращает количество людей, чья фамилия
     * встречается более одного раза.
     */
    public static int getSameLastNameCount(List<String> lastNames) {
        Map<String, Integer> frequencies = new HashMap<>();
        for (String lastName : lastNames) {
            frequencies.merge(lastName, 1, Integer::sum);
        }
        int result = 0;
        for (String lastName : lastNames) {
            if (frequencies.get(lastName) > 1) {
                result++;
            }
        }
        return result;
    }
}
