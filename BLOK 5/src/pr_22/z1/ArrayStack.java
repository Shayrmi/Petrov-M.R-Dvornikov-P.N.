package pr_22.z1;

import java.util.NoSuchElementException;

/** A small dynamically growing stack used by the RPN calculator. */
public final class ArrayStack<E> {
    private Object[] elements = new Object[8];
    private int size;

    public void push(E value) {
        if (value == null) {
            throw new IllegalArgumentException("Стек не принимает null");
        }
        if (size == elements.length) {
            Object[] expanded = new Object[elements.length * 2];
            System.arraycopy(elements, 0, expanded, 0, size);
            elements = expanded;
        }
        elements[size++] = value;
    }

    @SuppressWarnings("unchecked")
    public E pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Невозможно выполнить POP для пустого стека");
        }
        int index = --size;
        E value = (E) elements[index];
        elements[index] = null;
        return value;
    }

    @SuppressWarnings("unchecked")
    public E peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Стек пуст");
        }
        return (E) elements[size - 1];
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void clear() {
        for (int i = 0; i < size; i++) elements[i] = null;
        size = 0;
    }
}
