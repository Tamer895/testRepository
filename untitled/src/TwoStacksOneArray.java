import java.util.NoSuchElementException;

public class TwoStacksOneArray {
    private final int[] data = new int[6];
    private int top1 = -1;
    private int top2 = data.length;

    private boolean full() { return top1 + 1 == top2; }

    public void push1(int x) {
        if (full()) throw new IllegalStateException("Array full");
        data[++top1] = x;
    }

    public void push2(int x) {
        if (full()) throw new IllegalStateException("Array full");
        data[--top2] = x;
    }

    public int pop1() {
        if (top1 < 0) throw new NoSuchElementException("Stack 1 empty");
        return data[top1--];
    }

    public int pop2() {
        if (top2 == data.length) throw new NoSuchElementException("Stack 2 empty");
        return data[top2++];
    }

    public static void main(String[] args) {
        TwoStacksOneArray s = new TwoStacksOneArray();
        s.push1(10);
        s.push1(20);
        s.push2(100);
        s.push2(200);
        System.out.println("Stack 1: " + s.pop1() + " " + s.pop1());
        System.out.println("Stack 2: " + s.pop2() + " " + s.pop2());
    }
}
