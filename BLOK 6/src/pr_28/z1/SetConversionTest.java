package pr_28.z1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public final class SetConversionTest {
    private SetConversionTest() { }

    public static void main(String[] args) {
        Set<String> hashSet = new HashSet<>(Arrays.asList("pear", "apple", "banana", "apple"));
        Set<String> treeSet = new TreeSet<>(hashSet);
        check(treeSet.size() == 3, "TreeSet удаляет дубликаты");
        check(Arrays.asList("apple", "banana", "pear").equals(Arrays.asList(treeSet.toArray())),
                "TreeSet должен хранить элементы в естественном порядке");
        System.out.println("SetConversionTest: все проверки пройдены.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
