package pr_23.z3;

import pr_23.z4.AbstractQueue;

/** ООП-реализация циклической очереди на расширяемом массиве. */
public final class ArrayQueue<E> extends AbstractQueue<E> {
    // Инвариант: логические элементы находятся в size ячейках начиная с head по кругу.
    private Object[] elements = new Object[8];
    private int head;

    @Override
    protected void enqueueImpl(E element) {
        ensureCapacity(size + 1);
        elements[(head + size) % elements.length] = element;
    }

    @SuppressWarnings("unchecked")
    @Override protected E elementImpl() { return (E) elements[head]; }

    @SuppressWarnings("unchecked")
    @Override protected E dequeueImpl() {
        E result = (E) elements[head];
        elements[head] = null;
        head = (head + 1) % elements.length;
        if (size == 1) head = 0;
        return result;
    }

    @Override
    protected void clearImpl() {
        for (int i = 0; i < size; i++) elements[(head + i) % elements.length] = null;
        head = 0;
    }

    private void ensureCapacity(int required) {
        if (required <= elements.length) return;
        Object[] expanded = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) expanded[i] = elements[(head + i) % elements.length];
        elements = expanded;
        head = 0;
    }
}
