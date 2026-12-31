public class SinglyLinkedList {
    static class Node {
        int data;
        Node next;

        Node(int data) { this.data = data; }
    }

    private Node head;
    private Node tail;

    public void pushFront(int x) {
        Node node = new Node(x);
        node.next = head;
        head = node;
        if (tail == null) tail = node;
    }

    public void pushBack(int x) {
        Node node = new Node(x);
        if (head == null) head = tail = node;
        else {
            tail.next = node;
            tail = node;
        }
    }

    public Node find(int x) {
        for (Node cur = head; cur != null; cur = cur.next)
            if (cur.data == x) return cur;
        return null;
    }

    public int findIndex(int x) {
        int index = 0;
        for (Node cur = head; cur != null; cur = cur.next, index++)
            if (cur.data == x) return index;
        return -1;
    }

    public int get(int index) {
        if (index < 0) throw new IndexOutOfBoundsException();
        Node cur = head;
        while (cur != null && index > 0) {
            cur = cur.next;
            index--;
        }
        if (cur == null) throw new IndexOutOfBoundsException();
        return cur.data;
    }

    // node must belong to this list.
    public void insertAfter(Node node, int x) {
        if (node == null) throw new IllegalArgumentException("Null node");
        Node newNode = new Node(x);
        newNode.next = node.next;
        node.next = newNode;
        if (tail == node) tail = newNode;
    }

    public boolean removeValue(int x) {
        Node cur = head;
        Node prev = null;

        while (cur != null && cur.data != x) {
            prev = cur;
            cur = cur.next;
        }
        if (cur == null) return false;
        if (prev == null) head = cur.next;
        else prev.next = cur.next;
        if (tail == cur) tail = prev;
        return true;
    }

    public void reverse() {
        Node prev = null;
        Node cur = head;
        tail = head;

        while (cur != null) {
            Node next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        head = prev;
    }

    public void print() {
        for (Node cur = head; cur != null; cur = cur.next)
            System.out.print(cur.data + " -> ");
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.pushFront(5);
        list.pushFront(8);
        list.pushBack(3);
        list.print();
        list.removeValue(8);
        list.insertAfter(list.find(5), 99);
        list.print();
        System.out.println("Index of 99: " + list.findIndex(99));
        System.out.println("get(2): " + list.get(2));
        list.reverse();
        list.print();
    }
}
