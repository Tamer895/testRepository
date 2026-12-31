import java.util.Arrays;

public class TwoPointers {
    static void reverseArray(int[] a) {
        int left = 0, right = a.length - 1;
        while (left < right) {
            int temp = a[left];
            a[left] = a[right];
            a[right] = temp;
            left++;
            right--;
        }
    }

    static int removeDuplicatesSorted(int[] a) {
        if (a.length == 0) return 0;
        int write = 1;
        for (int read = 1; read < a.length; read++) {
            if (a[read] != a[write - 1]) a[write++] = a[read];
        }
        return write;
    }

    public static void main(String[] args) {
        int[] a = {1, 2, 3, 4, 5};
        reverseArray(a);
        System.out.println(Arrays.toString(a));

        int[] b = {1, 1, 2, 3, 3, 3, 7};
        int size = removeDuplicatesSorted(b);
        System.out.println(Arrays.toString(Arrays.copyOf(b, size)));
    }
}
