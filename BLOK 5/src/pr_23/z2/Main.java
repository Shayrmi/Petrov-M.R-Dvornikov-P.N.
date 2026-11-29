package pr_23.z2;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        ArrayQueueADT<Integer> queue = new ArrayQueueADT<>();
        ArrayQueueADT.enqueue(queue, 10);
        ArrayQueueADT.enqueue(queue, 20);
        ArrayQueueADT.enqueue(queue, 30);
        System.out.println("Очередь: size=" + ArrayQueueADT.size(queue)
                + ", первый=" + ArrayQueueADT.element(queue));
        System.out.println("Удалён: " + ArrayQueueADT.dequeue(queue));
        System.out.println("Очередь пуста: " + ArrayQueueADT.isEmpty(queue));
    }
}
