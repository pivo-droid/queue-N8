package structures;

// задание 1: кольцевая очередь заявок на массиве фиксированной ёмкости
// элемент это целый номер заявки, повторы разрешены
public class RequestQueue {

    private final int[] data;
    // индекс головы, то есть откуда берём и удаляем
    private int head = 0;
    // сколько заявок сейчас в очереди
    private int size = 0;

    public RequestQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("ёмкость должна быть положительной");
        }
        data = new int[capacity];
    }

    // добавляет заявку в хвост
    public void enqueue(int id) {
        if (isFull()) {
            throw new IllegalStateException("очередь переполнена");
        }
        // хвост стоит на head + size, а % возвращает нас в начало массива, когда дошли до конца
        int tail = (head + size) % data.length;
        data[tail] = id;
        size++;
    }

    // удаляет заявку из головы и возвращает её
    public int dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("очередь пуста");
        }
        int id = data[head];
        // голова сдвигается на один вперёд, тоже по кругу
        head = (head + 1) % data.length;
        size--;
        return id;
    }

    // показывает заявку в голове, не удаляя
    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("очередь пуста");
        }
        return data[head];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == data.length;
    }
}
