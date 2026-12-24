// Last updated: 12/24/2026, 9:57:45 AM
class LRUCache {

    class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    int capacity;
    HashMap<Integer, Node> map;
    Node head;
    Node tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(0, 0);
        tail = new Node(0, 0);

        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {

        if (!map.containsKey(key)) {
            return -1;
        }

        Node node = map.get(key);

        // Move recently used node to front
        remove(node);
        addFirst(node);

        return node.value;
    }

    public void put(int key, int value) {

        // If key already exists
        if (map.containsKey(key)) {
            Node node = map.get(key);

            node.value = value;

            remove(node);
            addFirst(node);

            return;
        }

        // Create new node
        Node node = new Node(key, value);

        map.put(key, node);
        addFirst(node);

        // If capacity exceeded
        if (map.size() > capacity) {

            Node last = tail.prev;

            remove(last);
            map.remove(last.key);
        }
    }

    // Add node after head
    public void addFirst(Node node) {

        node.next = head.next;
        node.prev = head;

        head.next.prev = node;
        head.next = node;
    }

    // Remove node
    public void remove(Node node) {

        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */