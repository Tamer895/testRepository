public class FastSlowPointers {
    static class Node {
        int data;
        Node next;

        Node(int data) { this.data = data; }
    }

    // Precondition: the list has no cycle.
    static Node findMiddle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    static boolean hasCycle(Node head) {
        Node slow = head, fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Node a = new Node(1), b = new Node(2), c = new Node(3);
        Node d = new Node(4), e = new Node(5);
        a.next = b; b.next = c; c.next = d; d.next = e;

        System.out.println("Middle: " + findMiddle(a).data);
        System.out.println("Has cycle: " + hasCycle(a));
        e.next = b;
        System.out.println("After linking last node to second: " + hasCycle(a));
    }
}
