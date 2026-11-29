package pr_23.z2;

/** ADT implementation: every operation receives the queue instance explicitly. */
public final class ArrayQueueADT<E> {
    // Инвариант: 0 <= size <= elements.length; логический порядок начинается с head.
    private Object[] elements;
    private int head;
    private int size;

    public ArrayQueueADT() { this(8); }
    public ArrayQueueADT(int capacity) {
        if (capacity < 1) throw new IllegalArgumentException("Вместимость должна быть положительной");
        elements = new Object[capacity];
    }

    // Предусловие: queue != null, element != null. Постусловие: элемент добавлен в конец.
    public static <E> void enqueue(ArrayQueueADT<E> queue, E element) {
        checkQueue(queue);
        if (element == null) throw new IllegalArgumentException("Очередь не принимает null");
        queue.ensureCapacity(queue.size + 1);
        queue.elements[(queue.head + queue.size) % queue.elements.length] = element;
        queue.size++;
    }

    @SuppressWarnings("unchecked")
    public static <E> E element(ArrayQueueADT<E> queue) {
        checkNotEmpty(queue);
        return (E) queue.elements[queue.head];
    }

    @SuppressWarnings("unchecked")
    public static <E> E dequeue(ArrayQueueADT<E> queue) {
        checkNotEmpty(queue);
        E result = (E) queue.elements[queue.head];
        queue.elements[queue.head] = null;
        queue.head = (queue.head + 1) % queue.elements.length;
        queue.size--;
        if (queue.size == 0) queue.head = 0;
        return result;
    }

    public static int size(ArrayQueueADT<?> queue) { checkQueue(queue); return queue.size; }
    public static boolean isEmpty(ArrayQueueADT<?> queue) { return size(queue) == 0; }
    public static void clear(ArrayQueueADT<?> queue) {
        checkQueue(queue);
        for (int i = 0; i < queue.size; i++) queue.elements[(queue.head + i) % queue.elements.length] = null;
        queue.head = 0;
        queue.size = 0;
    }

    private static void checkQueue(ArrayQueueADT<?> queue) {
        if (queue == null) throw new IllegalArgumentException("Экземпляр очереди не задан");
    }
    private static void checkNotEmpty(ArrayQueueADT<?> queue) {
        checkQueue(queue);
        if (queue.size == 0) throw new java.util.NoSuchElementException("Очередь пуста");
    }
    private void ensureCapacity(int required) {
        if (required <= elements.length) return;
        Object[] expanded = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) expanded[i] = elements[(head + i) % elements.length];
        elements = expanded;
        head = 0;
    }
}
