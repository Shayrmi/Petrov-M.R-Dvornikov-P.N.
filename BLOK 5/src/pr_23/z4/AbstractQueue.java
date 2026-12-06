package pr_23.z4;

public abstract class AbstractQueue<E> implements Queue<E> {
    // Инвариант: size >= 0; размер меняется только через публичные методы этого класса.
    protected int size;


    public final void enqueue(E element) {
        if (element == null) throw new IllegalArgumentException("Очередь не принимает null");
        enqueueImpl(element);
        size++;
    }


    public final E element() {
        ensureNotEmpty();
        return elementImpl();
    }


    public final E dequeue() {
        ensureNotEmpty();
        E result = dequeueImpl();
        size--;
        return result;
    }

    public final int size() { return size; }
    public final boolean isEmpty() { return size == 0; }


    public final void clear() {
        clearImpl();
        size = 0;
    }

    protected abstract void enqueueImpl(E element);
    protected abstract E elementImpl();
    protected abstract E dequeueImpl();
    protected abstract void clearImpl();

    private void ensureNotEmpty() {
        if (isEmpty()) throw new java.util.NoSuchElementException("Очередь пуста");
    }
}
