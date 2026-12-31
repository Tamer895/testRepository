import java.util.NoSuchElementException;

public class LinkedListStack {
    static class Node {
        String data;
        Node next;

        Node(String data, Node next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node head;
    private int count = 0;

    public boolean isEmpty() { return head == null; }
    public int size() { return count; }

    public void push(String x) {
        head = new Node(x, head);
        count++;
    }

    public String pop() {
        if (isEmpty()) throw new NoSuchElementException("Empty stack");
        String value = head.data;
        head = head.next;
        count--;
        return value;
    }

    public String peek() {
        if (isEmpty()) throw new NoSuchElementException("Empty stack");
        return head.data;
    }

    public static void main(String[] args) {
        LinkedListStack s = new LinkedListStack();
        s.push("]");
        s.push(")");
        s.push("(");
        s.push("[");
        while (!s.isEmpty()) System.out.print(s.pop());
    }
}
