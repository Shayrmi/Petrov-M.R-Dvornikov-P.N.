package pr_27.z1;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Словарь на основе хеш-таблицы с разрешением коллизий методом цепочек.
 * Методы названы в соответствии с заданием практической работы № 27.
 */
public final class Hashtab<V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final double MAX_LOAD_FACTOR = 0.75;

    private Entry<V>[] buckets;
    private int size;

    private static final class Entry<V> {
        private final String key;
        private V value;
        private Entry<V> next;

        private Entry(String key, V value, Entry<V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public Hashtab() {
        hashtabInit();
    }

    /**
     * hashtabHash: одинаковые строки всегда получают одинаковый индекс
     * в пределах текущей ёмкости таблицы.
     */
    public int hashtabHash(String key) {
        Objects.requireNonNull(key, "Ключ не может быть null");
        int hash = key.hashCode();
        hash ^= (hash >>> 16);
        return (hash & 0x7fffffff) % buckets.length;
    }

    /** hashtabInit: создаёт пустую таблицу начальной ёмкости. */
    @SuppressWarnings("unchecked")
    public void hashtabInit() {
        buckets = (Entry<V>[]) new Entry[DEFAULT_CAPACITY];
        size = 0;
    }

    /**
     * hashtabAdd: добавляет пару ключ-значение. Если ключ уже есть,
     * заменяет его значение. Коллизии обрабатываются цепочками.
     */
    public void hashtabAdd(String key, V value) {
        Objects.requireNonNull(key, "Ключ не может быть null");
        Objects.requireNonNull(value, "Значение не может быть null");

        int index = hashtabHash(key);
        for (Entry<V> entry = buckets[index]; entry != null; entry = entry.next) {
            if (entry.key.equals(key)) {
                entry.value = value;
                return;
            }
        }

        if ((size + 1.0) / buckets.length > MAX_LOAD_FACTOR) {
            resize(buckets.length * 2);
            index = hashtabHash(key);
        }

        buckets[index] = new Entry<>(key, value, buckets[index]);
        size++;
    }

    /** hashtabLookup: возвращает значение по ключу или null, если ключа нет. */
    public V hashtabLookup(String key) {
        Objects.requireNonNull(key, "Ключ не может быть null");
        int index = hashtabHash(key);
        for (Entry<V> entry = buckets[index]; entry != null; entry = entry.next) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    /** hashtabDelete: удаляет пару и возвращает её значение; при отсутствии возвращает null. */
    public V hashtabDelete(String key) {
        Objects.requireNonNull(key, "Ключ не может быть null");
        int index = hashtabHash(key);
        Entry<V> previous = null;
        Entry<V> current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }
                size--;
                return current.value;
            }
            previous = current;
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(String key) {
        return hashtabLookup(key) != null;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public List<String> keys() {
        List<String> result = new ArrayList<>(size);
        for (Entry<V> bucket : buckets) {
            for (Entry<V> entry = bucket; entry != null; entry = entry.next) {
                result.add(entry.key);
            }
        }
        return result;
    }

    private void resize(int newCapacity) {
        Entry<V>[] oldBuckets = buckets;
        @SuppressWarnings("unchecked")
        Entry<V>[] newBuckets = (Entry<V>[]) new Entry[newCapacity];
        buckets = newBuckets;

        for (Entry<V> bucket : oldBuckets) {
            Entry<V> entry = bucket;
            while (entry != null) {
                Entry<V> next = entry.next;
                int index = hashtabHash(entry.key);
                entry.next = buckets[index];
                buckets[index] = entry;
                entry = next;
            }
        }
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("{");
        boolean first = true;
        for (Entry<V> bucket : buckets) {
            for (Entry<V> entry = bucket; entry != null; entry = entry.next) {
                if (!first) {
                    result.append(", ");
                }
                result.append(entry.key).append('=').append(entry.value);
                first = false;
            }
        }
        return result.append('}').toString();
    }
}
