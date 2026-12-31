import java.util.HashMap;

public class LRUCache {
    static class Node {
        String page;
        Node prev, next;

        Node(String page) { this.page = page; }
    }

    private final int capacity;
    private final HashMap<String, Node> positions = new HashMap<>();
    private Node head, tail;

    public LRUCache(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException();
        this.capacity = capacity;
    }

    private void unlink(Node node) {
        if (node.prev != null) node.prev.next = node.next;
        else head = node.next;
        if (node.next != null) node.next.prev = node.prev;
        else tail = node.prev;
        node.prev = node.next = null;
    }

    private void addFront(Node node) {
        node.next = head;
        if (head != null) head.prev = node;
        else tail = node;
        head = node;
    }

    public void access(String page) {
        if (capacity == 0) return;
        Node node = positions.get(page);
        if (node != null) {
            unlink(node);
            addFront(node);
            return;
        }
        node = new Node(page);
        positions.put(page, node);
        addFront(node);
        if (positions.size() > capacity) {
            positions.remove(tail.page);
            unlink(tail);
        }
    }

    public void print() {
        for (Node p = head; p != null; p = p.next)
            System.out.print(p.page + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(3);
        for (String page : new String[]{"A", "B", "C", "A", "D"}) {
            cache.access(page);
            cache.print();
        }
    }
}
