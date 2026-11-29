package pr_23.z1;

/** Module implementation: one queue is stored in static class fields. */
public final class ArrayQueueModule {
    // Инвариант: 0 <= size <= elements.length; head указывает на первый элемент,
    // элементы очереди занимают size ячеек по кругу начиная с head.
    private static Object[] elements = new Object[8];
    private static int head;
    private static int size;

    private ArrayQueueModule() { }

    // Предусловие: element != null. Постусловие: size увеличен на 1, element добавлен в конец.
    public static void enqueue(Object element) {
        if (element == null) throw new IllegalArgumentException("Очередь не принимает null");
        ensureCapacity(size + 1);
        elements[(head + size) % elements.length] = element;
        size++;
    }

    // Предусловие: !isEmpty(). Постусловие: состояние очереди не изменилось.
    public static Object element() {
        ensureNotEmpty();
        return elements[head];
    }

    // Предусловие: !isEmpty(). Постусловие: первый элемент удалён, size уменьшен на 1.
    public static Object dequeue() {
        ensureNotEmpty();
        Object result = elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        if (size == 0) head = 0;
        return result;
    }

    public static int size() { return size; }
    public static boolean isEmpty() { return size == 0; }

    // Постусловие: очередь пуста, size == 0.
    public static void clear() {
        for (int i = 0; i < size; i++) elements[(head + i) % elements.length] = null;
        head = 0;
        size = 0;
    }

    private static void ensureNotEmpty() {
        if (isEmpty()) throw new java.util.NoSuchElementException("Очередь пуста");
    }
    private static void ensureCapacity(int required) {
        if (required <= elements.length) return;
        Object[] expanded = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) expanded[i] = elements[(head + i) % elements.length];
        elements = expanded;
        head = 0;
    }
}
