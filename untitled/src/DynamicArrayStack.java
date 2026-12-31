import java.util.ArrayList;
import java.util.NoSuchElementException;

public class DynamicArrayStack {
    private final ArrayList<Integer> data = new ArrayList<>();

    public boolean isEmpty() { return data.isEmpty(); }
    public int size() { return data.size(); }

    public void push(int x) {
        data.add(x);
    }

    public int pop() {
        if (isEmpty()) throw new NoSuchElementException("Empty stack");
        return data.remove(data.size() - 1);
    }

    public int peek() {
        if (isEmpty()) throw new NoSuchElementException("Empty stack");
        return data.get(data.size() - 1);
    }

    public static void main(String[] args) {
        DynamicArrayStack s = new DynamicArrayStack();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Top: " + s.peek());
        System.out.println("Size: " + s.size());
        while (!s.isEmpty()) System.out.println("Pop: " + s.pop());
    }
}
