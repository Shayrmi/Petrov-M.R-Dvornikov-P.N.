package pr_27.z2;

import java.util.Objects;

/** Элемент очереди с приоритетом. Меньшее число означает более высокий приоритет. */
public final class PriorityItem implements Comparable<PriorityItem> {
    private final int priority;
    private final int id;
    private final String description;

    public PriorityItem(int priority, int id, String description) {
        this.priority = priority;
        this.id = id;
        this.description = Objects.requireNonNull(description, "Описание не может быть null");
    }

    public int getPriority() {
        return priority;
    }

    public int getId() {
        return id;
    }

    @Override
    public int compareTo(PriorityItem other) {
        int byPriority = Integer.compare(priority, other.priority);
        return byPriority != 0 ? byPriority : Integer.compare(id, other.id);
    }

    @Override
    public String toString() {
        return "PriorityItem{id=" + id + ", priority=" + priority
                + ", description='" + description + "'}";
    }
}
