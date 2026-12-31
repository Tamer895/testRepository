import java.util.Arrays;
import java.util.NoSuchElementException;

public class DynamicArray {
    private int[] data = new int[1];
    private int size = 0;

    public int size() { return size; }
    public int capacity() { return data.length; }

    private void grow() {
        data = Arrays.copyOf(data, data.length * 2);
    }

    public void pushBack(int value) {
        if (size == data.length) grow();
        data[size++] = value;
    }

    public int popBack() {
        if (size == 0) throw new NoSuchElementException("Empty array");
        return data[--size];
    }

    private void checkIndex(int i) {
        if (i < 0 || i >= size) throw new IndexOutOfBoundsException();
    }

    public int get(int i) {
        checkIndex(i);
        return data[i];
    }

    public void set(int i, int value) {
        checkIndex(i);
        data[i] = value;
    }

    public void insertAt(int pos, int value) {
        if (pos < 0 || pos > size) throw new IndexOutOfBoundsException();
        if (size == data.length) grow();
        for (int i = size; i > pos; i--) data[i] = data[i - 1];
        data[pos] = value;
        size++;
    }

    public void removeAt(int pos) {
        checkIndex(pos);
        for (int i = pos; i < size - 1; i++) data[i] = data[i + 1];
        size--;
    }

    public void print() {
        System.out.println(Arrays.toString(Arrays.copyOf(data, size)));
    }

    public static void main(String[] args) {
        DynamicArray a = new DynamicArray();
        for (int i = 1; i <= 10; i++) {
            a.pushBack(i);
            System.out.println("Size: " + a.size() + ", capacity: " + a.capacity());
        }
        a.set(1, 20);
        a.insertAt(0, 99);
        a.removeAt(2);
        System.out.println("Popped: " + a.popBack());
        a.print();
    }
}
