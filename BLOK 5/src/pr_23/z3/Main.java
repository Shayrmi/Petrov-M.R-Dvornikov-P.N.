package pr_23.z3;

public final class Main {
    private Main() { }
    public static void main(String[] args) {
        ArrayQueue<String> queue = new ArrayQueue<>();
        queue.enqueue("A"); queue.enqueue("B"); queue.enqueue("C");
        System.out.println("Первый: " + queue.element());
        System.out.println("Удалён: " + queue.dequeue());
        queue.enqueue("D");
        System.out.println("Размер после операций: " + queue.size());
        while (!queue.isEmpty()) System.out.println(queue.dequeue());
    }
}
