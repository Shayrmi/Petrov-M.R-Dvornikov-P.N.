package pr_23.z1;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        ArrayQueueModule.clear();
        ArrayQueueModule.enqueue("первый");
        ArrayQueueModule.enqueue("второй");
        ArrayQueueModule.enqueue("третий");
        System.out.println("Первый элемент: " + ArrayQueueModule.element());
        System.out.println("Удалён: " + ArrayQueueModule.dequeue());
        System.out.println("Размер: " + ArrayQueueModule.size());
        ArrayQueueModule.clear();
        System.out.println("После clear очередь пуста: " + ArrayQueueModule.isEmpty());
    }
}
