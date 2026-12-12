package structures;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RequestQueueTest {

    @Test
    void newQueueIsEmpty() {
        RequestQueue queue = new RequestQueue(3);
        assertTrue(queue.isEmpty());
        assertFalse(queue.isFull());
        assertEquals(0, queue.size());
    }

    @Test
    void queueBecomesFull() {
        RequestQueue queue = new RequestQueue(2);
        queue.enqueue(1);
        assertFalse(queue.isEmpty());
        assertFalse(queue.isFull());
        queue.enqueue(2);
        assertTrue(queue.isFull());
        assertEquals(2, queue.size());
    }

    // первым пришёл, первым вышел
    @Test
    void fifoOrder() {
        RequestQueue queue = new RequestQueue(5);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        assertEquals(10, queue.dequeue());
        assertEquals(20, queue.dequeue());
        assertEquals(30, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    @Test
    void peekDoesNotRemove() {
        RequestQueue queue = new RequestQueue(3);
        queue.enqueue(7);
        queue.enqueue(8);
        assertEquals(7, queue.peek());
        assertEquals(7, queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    void duplicatesAreAllowed() {
        RequestQueue queue = new RequestQueue(3);
        queue.enqueue(5);
        queue.enqueue(5);
        queue.enqueue(5);
        assertEquals(5, queue.dequeue());
        assertEquals(5, queue.dequeue());
        assertEquals(5, queue.dequeue());
    }

    // хвост и голова переходят через конец массива и возвращаются в начало
    @Test
    void indexesWrapAround() {
        RequestQueue queue = new RequestQueue(3);
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        assertEquals(1, queue.dequeue());
        // хвост уходит на освободившееся место в начале массива
        queue.enqueue(4);
        assertTrue(queue.isFull());
        assertEquals(2, queue.dequeue());
        assertEquals(3, queue.dequeue());
        assertEquals(4, queue.dequeue());
        assertTrue(queue.isEmpty());
    }

    // много кругов подряд
    @Test
    void manyCircles() {
        RequestQueue queue = new RequestQueue(4);
        for (int i = 0; i < 100; i++) {
            queue.enqueue(i);
            assertEquals(i, queue.dequeue());
        }
        assertTrue(queue.isEmpty());
    }

    @Test
    void dequeueFromEmptyThrows() {
        RequestQueue queue = new RequestQueue(2);
        assertThrows(IllegalStateException.class, () -> queue.dequeue());
    }

    @Test
    void peekFromEmptyThrows() {
        RequestQueue queue = new RequestQueue(2);
        assertThrows(IllegalStateException.class, () -> queue.peek());
    }

    @Test
    void enqueueToFullThrows() {
        RequestQueue queue = new RequestQueue(2);
        queue.enqueue(1);
        queue.enqueue(2);
        assertThrows(IllegalStateException.class, () -> queue.enqueue(3));
    }

    // после ошибки очередь осталась как была
    @Test
    void failedEnqueueKeepsQueue() {
        RequestQueue queue = new RequestQueue(2);
        queue.enqueue(1);
        queue.enqueue(2);
        assertThrows(IllegalStateException.class, () -> queue.enqueue(3));
        assertEquals(2, queue.size());
        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
    }

    @Test
    void capacityMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> new RequestQueue(0));
        assertThrows(IllegalArgumentException.class, () -> new RequestQueue(-5));
    }
}
