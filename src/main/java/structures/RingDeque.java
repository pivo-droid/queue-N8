package structures;

// задание 3: кольцевой дек целых чисел на массиве фиксированной ёмкости
public class RingDeque {

    private final int[] data;
    // индекс первого элемента
    private int head = 0;
    private int size = 0;

    public RingDeque(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("ёмкость должна быть положительной");
        }
        data = new int[capacity];
    }

    public void addFirst(int x) {
        if (isFull()) {
            throw new IllegalStateException("дек переполнен");
        }
        // голова сдвигается назад по кругу, поэтому прибавляем длину, чтобы не уйти в минус
        head = (head - 1 + data.length) % data.length;
        data[head] = x;
        size++;
    }

    public void addLast(int x) {
        if (isFull()) {
            throw new IllegalStateException("дек переполнен");
        }
        data[(head + size) % data.length] = x;
        size++;
    }

    public int removeFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("дек пуст");
        }
        int x = data[head];
        head = (head + 1) % data.length;
        size--;
        return x;
    }

    public int removeLast() {
        if (isEmpty()) {
            throw new IllegalStateException("дек пуст");
        }
        int x = data[(head + size - 1) % data.length];
        size--;
        return x;
    }

    public int getFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("дек пуст");
        }
        return data[head];
    }

    public int getLast() {
        if (isEmpty()) {
            throw new IllegalStateException("дек пуст");
        }
        return data[(head + size - 1) % data.length];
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
