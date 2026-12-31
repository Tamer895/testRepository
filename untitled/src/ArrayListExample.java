import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<Integer> a = new ArrayList<>(List.of(10, 20, 30));
        a.add(40);
        a.add(1, 99);
        a.remove(2); // Remove by index
        a.remove(a.size() - 1);

        System.out.println("Size: " + a.size());
        // ArrayList does not expose its internal capacity.
        System.out.println("First element: " + a.get(0));
        System.out.println(a); // [10, 99, 30]
    }
}
