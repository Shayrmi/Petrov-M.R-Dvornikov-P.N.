package pr_27.z2;

import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;

/** Демонстрация Set и очереди с приоритетом из 10 элементов (задание 4). */
public final class Main {
    private Main() { }

    public static void main(String[] args) {
        Set<PriorityItem> uniqueItems = new TreeSet<>();
        PriorityQueue<PriorityItem> queue = new PriorityQueue<>();

        int[] priorities = {5, 1, 3, 2, 4, 1, 3, 2, 5, 4};
        for (int i = 0; i < priorities.length; i++) {
            PriorityItem item = new PriorityItem(priorities[i], i + 1, "Задача " + (i + 1));
            uniqueItems.add(item);
            queue.offer(item);
        }

        System.out.println("Набор Set содержит элементов: " + uniqueItems.size());
        System.out.println("Очередь с приоритетом содержит элементов: " + queue.size());
        System.out.println("Извлечение первых четырёх элементов по приоритету:");
        for (int i = 0; i < 4; i++) {
            System.out.println(queue.poll());
        }
        System.out.println("Осталось в очереди: " + queue.size());
    }
}
