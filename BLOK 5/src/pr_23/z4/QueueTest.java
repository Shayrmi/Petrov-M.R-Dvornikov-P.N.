package pr_23.z4;

import pr_23.z1.ArrayQueueModule;
import pr_23.z2.ArrayQueueADT;
import pr_23.z3.ArrayQueue;

/** Smoke tests for all queue implementations from practical work 23. */
public final class QueueTest {
    private int passed;
    public static void main(String[] args) { new QueueTest().run(); }
    private void run() {
        testModule(); testAdt(); testArrayQueue(); testLinkedQueue();
        System.out.println("Queue tests passed: " + passed);
    }
    private void testModule() {
        ArrayQueueModule.clear();
        ArrayQueueModule.enqueue(1); ArrayQueueModule.enqueue(2);
        equal(1, ArrayQueueModule.element()); equal(1, ArrayQueueModule.dequeue());
        equal(1, ArrayQueueModule.size()); ArrayQueueModule.clear();
        check(ArrayQueueModule.isEmpty()); expectFailure(ArrayQueueModule::dequeue);
    }
    private void testAdt() {
        ArrayQueueADT<Integer> q = new ArrayQueueADT<>(2);
        ArrayQueueADT.enqueue(q, 4); ArrayQueueADT.enqueue(q, 5); ArrayQueueADT.enqueue(q, 6);
        equal(4, ArrayQueueADT.dequeue(q)); equal(5, ArrayQueueADT.element(q));
        ArrayQueueADT.clear(q); check(ArrayQueueADT.isEmpty(q));
    }
    private void testArrayQueue() {
        ArrayQueue<Integer> q = new ArrayQueue<>();
        for (int i = 0; i < 30; i++) q.enqueue(i);
        for (int i = 0; i < 15; i++) equal(i, q.dequeue());
        for (int i = 30; i < 45; i++) q.enqueue(i);
        for (int i = 15; i < 45; i++) equal(i, q.dequeue());
        check(q.isEmpty()); expectFailure(q::element);
    }
    private void testLinkedQueue() {
        LinkedQueue<String> q = new LinkedQueue<>();
        q.enqueue("first"); q.enqueue("second");
        equal("first", q.dequeue()); equal("second", q.element());
        equal(1, q.size()); q.clear(); check(q.isEmpty());
    }
    private void equal(Object expected, Object actual) {
        if (!expected.equals(actual)) throw new AssertionError("Expected " + expected + ", got " + actual);
        passed++;
    }
    private void check(boolean value) { if (!value) throw new AssertionError("Condition is false"); passed++; }
    private void expectFailure(Runnable action) {
        try { action.run(); throw new AssertionError("Expected NoSuchElementException"); }
        catch (java.util.NoSuchElementException expected) { passed++; }
    }
}
