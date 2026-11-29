package pr_23.z4;

/** FIFO queue implemented with a singly linked list. */
public final class LinkedQueue<E> extends AbstractQueue<E> {
    private static final class Node<E> {
        private final E value;
        private Node<E> next;
        private Node(E value) { this.value = value; }
    }
    // Инвариант: head — первый узел, tail — последний; при size == 0 оба равны null.
    private Node<E> head;
    private Node<E> tail;

    @Override
    protected void enqueueImpl(E element) {
        Node<E> node = new Node<>(element);
        if (tail == null) head = tail = node;
        else { tail.next = node; tail = node; }
    }

    @Override protected E elementImpl() { return head.value; }

    @Override
    protected E dequeueImpl() {
        E result = head.value;
        head = head.next;
        if (head == null) tail = null;
        return result;
    }

    @Override protected void clearImpl() { head = null; tail = null; }
}
