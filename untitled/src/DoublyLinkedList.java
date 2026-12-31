public class DoublyLinkedList {
    static class Node {
        int data;
        Node prev, next;

        Node(int x) { data = x; }
    }

    private Node head, tail;

    public Node pushBack(int x) {
        Node node = new Node(x);
        node.prev = tail;
        if (tail != null) tail.next = node;
        else head = node;
        tail = node;
        return node;
    }

    public Node pushFront(int x) {
        Node node = new Node(x);
        node.next = head;
        if (head != null) head.prev = node;
        else tail = node;
        head = node;
        return node;
    }

    // node must belong to this list.
    public void removeNode(Node node) {
        if (node == null) return;
        if (node.prev != null) node.prev.next = node.next;
        else head = node.next;
        if (node.next != null) node.next.prev = node.prev;
        else tail = node.prev;
        node.prev = node.next = null;
    }

    public void printForward() {
        for (Node p = head; p != null; p = p.next) System.out.print(p.data + " ");
        System.out.println();
    }

    public void printBackward() {
        for (Node p = tail; p != null; p = p.prev) System.out.print(p.data + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        Node first = list.pushFront(1);
        Node middle = list.pushBack(2);
        Node last = list.pushBack(3);
        list.printForward();
        list.printBackward();
        list.removeNode(middle);
        list.printForward();
        list.removeNode(first);
        list.removeNode(last);
        list.printForward(); // Empty
    }
}
