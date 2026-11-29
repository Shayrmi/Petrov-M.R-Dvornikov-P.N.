package pr_28.z3;

public final class DoubleHashTableTest {
    private DoubleHashTableTest() { }

    public static void main(String[] args) {
        DoubleHashTable<String> table = new DoubleHashTable<>();
        table.put(0.25, "quarter");
        table.put(-4.75, "negative");
        table.put(10.125, "fraction");
        check("quarter".equals(table.get(0.25)), "Поиск вещественного ключа");
        check("negative".equals(table.get(-4.75)), "Поиск отрицательного ключа");
        check(table.containsKey(10.125), "Проверка наличия ключа");
        table.put(0.25, "updated");
        check(table.size() == 3, "Повторный ключ обновляет значение");
        check("updated".equals(table.get(0.25)), "Обновлённое значение");
        check("negative".equals(table.remove(-4.75)), "Удаление ключа");
        check(!table.containsKey(-4.75), "Удалённого ключа больше нет");

        for (int i = 0; i < 100; i++) {
            table.put(i + 0.5, "v" + i);
        }
        check(table.size() == 102, "Таблица должна расширяться");
        check("v77".equals(table.get(77.5)), "Поиск после расширения");

        boolean rejected = false;
        try {
            table.put(Double.NaN, "not-real");
        } catch (IllegalArgumentException expected) {
            rejected = true;
        }
        check(rejected, "NaN не является конечным вещественным ключом");
        System.out.println("DoubleHashTableTest: все проверки пройдены.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
