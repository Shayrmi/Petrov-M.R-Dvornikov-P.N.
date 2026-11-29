package pr_23.z4;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        LinkedQueue<Integer> queue = new LinkedQueue<>();
        queue.enqueue(1); queue.enqueue(2); queue.enqueue(3);
        System.out.println("Первый: " + queue.element());
        System.out.println("Извлечён: " + queue.dequeue());
        System.out.println("Размер: " + queue.size());
        QueueTest.main(new String[0]);
    }
}
