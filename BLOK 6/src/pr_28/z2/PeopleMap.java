package pr_28.z2;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class PeopleMap {
    private PeopleMap() { }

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


    public static int getSameLastNameCount(Map<String, String> people) {
        Set<String> uniqueLastNames = new HashSet<>(people.keySet());
        return people.size() - uniqueLastNames.size();
    }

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
