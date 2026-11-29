package pr_27.z1;

/** Демонстрация заданий 1–3 практической работы № 27. */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        Hashtab<String> dictionary = new Hashtab<>();
        dictionary.hashtabInit();

        dictionary.hashtabAdd("Ivanov", "111-11-11");
        dictionary.hashtabAdd("Petrov", "222-22-22");
        dictionary.hashtabAdd("Sidorov", "333-33-33");
        dictionary.hashtabAdd("Smirnov", "444-44-44");
        dictionary.hashtabAdd("Volkov", "555-55-55");
        dictionary.hashtabAdd("Fedorov", "666-66-66");
        dictionary.hashtabAdd("Kozlov", "777-77-77");
        dictionary.hashtabAdd("Novikov", "888-88-88");
        dictionary.hashtabAdd("Pavlov", "999-99-99");
        dictionary.hashtabAdd("Lebedev", "000-00-00");

        System.out.println("Словарь из 10 элементов:");
        System.out.println(dictionary);
        System.out.println("Поиск Petrov: " + dictionary.hashtabLookup("Petrov"));
        System.out.println("Удалено значение для Sidorov: " + dictionary.hashtabDelete("Sidorov"));
        System.out.println("Словарь после удаления:");
        System.out.println(dictionary);
    }
}
