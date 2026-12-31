import java.util.NoSuchElementException;

public class FixedArrayStack {
    private final int[] data = new int[3];
    private int top = 0; // Number of elements

    public boolean isEmpty() { return top == 0; }
    public int size() { return top; }

    public void push(int x) {
        if (top == data.length) throw new IllegalStateException("Stack overflow");
        data[top++] = x;
    }

    public int pop() {
        if (isEmpty()) throw new NoSuchElementException("Stack underflow");
        return data[--top];
    }

    public int peek() {
        if (isEmpty()) throw new NoSuchElementException("Stack underflow");
        return data[top - 1];
    }

    public static void main(String[] args) {
        FixedArrayStack s = new FixedArrayStack();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Top: " + s.peek());

        try { s.push(40); }
        catch (IllegalStateException e) { System.out.println(e.getMessage()); }

        while (!s.isEmpty()) System.out.println("Pop: " + s.pop());

        try { s.pop(); }
        catch (NoSuchElementException e) { System.out.println(e.getMessage()); }
    }
}
