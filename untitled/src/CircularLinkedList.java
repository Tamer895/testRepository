public class CircularLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) { this.data = data; }
    }

    static int josephus(int n, int k) {
        if (n <= 0 || k <= 0) throw new IllegalArgumentException();

        Node head = new Node(1);
        Node tail = head;
        for (int i = 2; i <= n; i++) {
            tail.next = new Node(i);
            tail = tail.next;
        }
        tail.next = head;

        Node prev = tail;
        System.out.print("Elimination order: ");
        while (prev.next != prev) {
            for (int i = 1; i < k; i++) prev = prev.next;
            Node victim = prev.next;
            System.out.print(victim.data + " ");
            prev.next = victim.next;
        }
        System.out.println();
        return prev.data;
    }

    public static void main(String[] args) {
        int winner = josephus(7, 3);
        System.out.println("Winner: " + winner); // 4
    }
}
