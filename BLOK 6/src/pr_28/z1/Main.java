package pr_28.z1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/** Задание 1: преобразование HashSet в TreeSet. */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        Set<String> hashSet = new HashSet<>(Arrays.asList(
                "pear", "apple", "orange", "banana", "grape", "kiwi", "apple"
        ));
        Set<String> treeSet = new TreeSet<>(hashSet);

        System.out.println("Исходный HashSet: " + hashSet);
        System.out.println("TreeSet в отсортированном порядке: " + treeSet);
    }
}
