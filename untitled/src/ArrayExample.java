import java.util.Arrays;

public class ArrayExample {
    static int insertAt(int[] a, int size, int pos, int value) {
        if (pos < 0 || pos > size) throw new IndexOutOfBoundsException();
        if (size == a.length) throw new IllegalStateException("Array is full");

        for (int i = size; i > pos; i--) a[i] = a[i - 1];
        a[pos] = value;
        return size + 1;
    }

    static int removeAt(int[] a, int size, int pos) {
        if (pos < 0 || pos >= size) throw new IndexOutOfBoundsException();

        for (int i = pos; i < size - 1; i++) a[i] = a[i + 1];
        return size - 1;
    }

    static int linearSearch(int[] a, int size, int value) {
        for (int i = 0; i < size; i++)
            if (a[i] == value) return i;
        return -1;
    }

    static void print(int[] a, int size) {
        System.out.println(Arrays.toString(Arrays.copyOf(a, size)));
    }

    public static void main(String[] args) {
        int[] a = new int[10];
        a[0] = 10; a[1] = 20; a[2] = 30; a[3] = 40;
        int size = 4;
        print(a, size);
        System.out.println("a[2] = " + a[2]);
        // Java does not expose raw memory addresses.
        size = insertAt(a, size, 1, 99);
        print(a, size);
        size = removeAt(a, size, 3);
        print(a, size);
        System.out.println("Index of 99: " + linearSearch(a, size, 99));
    }
}
