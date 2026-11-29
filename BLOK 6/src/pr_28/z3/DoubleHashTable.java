package pr_28.z3;

import java.util.Objects;

/**
 * Хеш-таблица с вещественными ключами (double), разрешение коллизий —
 * открытая адресация с линейным пробированием.
 * Поддерживает отрицательные числа и автоматически увеличивает ёмкость.
 */
public final class DoubleHashTable<V> {
    private static final byte EMPTY = 0;
    private static final byte OCCUPIED = 1;
    private static final byte DELETED = 2;
    private static final int DEFAULT_CAPACITY = 16;
    private static final double MAX_LOAD_FACTOR = 0.65;

    private double[] keys;
    private Object[] values;
    private byte[] states;
    private int size;
    private int usedSlots;

    public DoubleHashTable() {
        allocate(DEFAULT_CAPACITY);
    }

    public void put(double key, V value) {
        validateKey(key);
        Objects.requireNonNull(value, "Значение не может быть null");
        if ((usedSlots + 1.0) / keys.length > MAX_LOAD_FACTOR) {
            resize(keys.length * 2);
        }

        int index = findSlot(key);
        if (states[index] != OCCUPIED) {
            if (states[index] == EMPTY) {
                usedSlots++;
            }
            keys[index] = normalizeZero(key);
            states[index] = OCCUPIED;
            size++;
        }
        values[index] = value;
    }

    @SuppressWarnings("unchecked")
    public V get(double key) {
        validateKey(key);
        int index = findExisting(key);
        return index < 0 ? null : (V) values[index];
    }

    public boolean containsKey(double key) {
        validateKey(key);
        return findExisting(key) >= 0;
    }

    @SuppressWarnings("unchecked")
    public V remove(double key) {
        validateKey(key);
        int index = findExisting(key);
        if (index < 0) {
            return null;
        }
        V oldValue = (V) values[index];
        values[index] = null;
        states[index] = DELETED;
        size--;
        return oldValue;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        allocate(DEFAULT_CAPACITY);
    }

    /** Возвращает индекс для ключа в текущей таблице. */
    public int hash(double key) {
        validateKey(key);
        long bits = Double.doubleToLongBits(normalizeZero(key));
        // Смешивание 64-битного представления числа уменьшает влияние
        // совпадающих старших/младших битов на распределение по корзинам.
        bits ^= (bits >>> 33);
        bits *= 0xff51afd7ed558ccdL;
        bits ^= (bits >>> 33);
        bits *= 0xc4ceb9fe1a85ec53L;
        bits ^= (bits >>> 33);
        int hash = (int) (bits ^ (bits >>> 32));
        return hash & (keys.length - 1);
    }

    private int findSlot(double key) {
        int index = hash(key);
        int firstDeleted = -1;
        while (states[index] != EMPTY) {
            if (states[index] == OCCUPIED && sameKey(keys[index], key)) {
                return index;
            }
            if (states[index] == DELETED && firstDeleted < 0) {
                firstDeleted = index;
            }
            index = (index + 1) & (keys.length - 1);
        }
        return firstDeleted >= 0 ? firstDeleted : index;
    }

    private int findExisting(double key) {
        int index = hash(key);
        int checked = 0;
        while (states[index] != EMPTY && checked < keys.length) {
            if (states[index] == OCCUPIED && sameKey(keys[index], key)) {
                return index;
            }
            index = (index + 1) & (keys.length - 1);
            checked++;
        }
        return -1;
    }

    private boolean sameKey(double first, double second) {
        return Double.doubleToLongBits(normalizeZero(first))
                == Double.doubleToLongBits(normalizeZero(second));
    }

    private double normalizeZero(double value) {
        return value == 0.0d ? 0.0d : value;
    }

    private void validateKey(double key) {
        if (!Double.isFinite(key)) {
            throw new IllegalArgumentException("Ключ должен быть конечным вещественным числом");
        }
    }

    private void resize(int newCapacity) {
        double[] oldKeys = keys;
        Object[] oldValues = values;
        byte[] oldStates = states;
        allocate(newCapacity);
        for (int i = 0; i < oldKeys.length; i++) {
            if (oldStates[i] == OCCUPIED) {
                @SuppressWarnings("unchecked")
                V value = (V) oldValues[i];
                put(oldKeys[i], value);
            }
        }
    }

    private void allocate(int capacity) {
        keys = new double[capacity];
        values = new Object[capacity];
        states = new byte[capacity];
        size = 0;
        usedSlots = 0;
    }
}
