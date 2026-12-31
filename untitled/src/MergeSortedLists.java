public class MergeSortedLists {
    static class Node {
        int data;
        Node next;

        Node(int data) { this.data = data; }
    }

    static Node mergeSorted(Node a, Node b) {
        Node dummy = new Node(0);
        Node tail = dummy;
        while (a != null && b != null) {
            if (a.data <= b.data) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }
        tail.next = a != null ? a : b;
        return dummy.next;
    }

    public static void main(String[] args) {
        Node a = new Node(1), b = new Node(4), c = new Node(7);
        a.next = b; b.next = c;
        Node d = new Node(2), e = new Node(3), f = new Node(8), g = new Node(9);
        d.next = e; e.next = f; f.next = g;

        Node merged = mergeSorted(a, d);
        for (Node p = merged; p != null; p = p.next)
            System.out.print(p.data + " ");
        System.out.println();
    }
}
