package pr_23.z4;

/** Общая логика Queue: проверки предусловий и изменение размера. */
public abstract class AbstractQueue<E> implements Queue<E> {
    // Инвариант: size >= 0; размер меняется только через публичные методы этого класса.
    protected int size;

    @Override
    public final void enqueue(E element) {
        if (element == null) throw new IllegalArgumentException("Очередь не принимает null");
        enqueueImpl(element);
        size++;
    }

    @Override
    public final E element() {
        ensureNotEmpty();
        return elementImpl();
    }

    @Override
    public final E dequeue() {
        ensureNotEmpty();
        E result = dequeueImpl();
        size--;
        return result;
    }

    @Override public final int size() { return size; }
    @Override public final boolean isEmpty() { return size == 0; }

    @Override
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
