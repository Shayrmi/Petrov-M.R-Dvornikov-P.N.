package pr_27.z2;

import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeSet;

public final class PriorityQueueTest {
    private PriorityQueueTest() { }

    public static void main(String[] args) {
        PriorityQueue<PriorityItem> queue = new PriorityQueue<>();
        Set<PriorityItem> set = new TreeSet<>();
        for (int i = 0; i < 10; i++) {
            PriorityItem item = new PriorityItem((i * 7) % 4, i, "item" + i);
            queue.offer(item);
            set.add(item);
        }
        check(queue.size() == 10, "Очередь должна содержать 10 элементов");
        check(set.size() == 10, "Set должен содержать 10 уникальных элементов");
        int previousPriority = Integer.MIN_VALUE;
        while (!queue.isEmpty()) {
            int currentPriority = queue.poll().getPriority();
            check(currentPriority >= previousPriority, "Извлечение должно идти по приоритету");
            previousPriority = currentPriority;
        }
        System.out.println("PriorityQueueTest: все проверки пройдены.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
