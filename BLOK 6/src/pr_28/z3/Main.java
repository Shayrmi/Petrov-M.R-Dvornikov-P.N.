package pr_28.z3;

/** Задание 3: демонстрация хеш-таблицы с вещественными ключами. */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        DoubleHashTable<String> table = new DoubleHashTable<>();
        table.put(3.14, "Пи");
        table.put(2.718, "Число e");
        table.put(-12.5, "Отрицательный ключ");
        table.put(0.125, "Дробный ключ");

        System.out.println("Размер таблицы: " + table.size());
        System.out.println("Поиск ключа 3.14: " + table.get(3.14));
        System.out.println("Удалённое значение: " + table.remove(2.718));
        System.out.println("Ключ 2.718 присутствует: " + table.containsKey(2.718));
    }
}
