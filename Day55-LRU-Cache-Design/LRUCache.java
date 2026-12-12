import java.util.*;
class LRUCache {
    // Node of Doubly Linked List
    class Node {
        int key, value;
        Node prev, next;
        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
    private int capacity;
    // HashMap stores key and its corresponding Node
    private Map<Integer, Node> map;
    // Dummy head and tail nodes
    // Head = Most Recently Used (MRU)
    // Tail = Least Recently Used (LRU)
    private Node head, tail;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        map = new HashMap<>();
        // Create dummy head and tail nodes
        // These help avoid extra null checks
        head = new Node(0, 0);
        tail = new Node(0, 0);
        // Connect head and tail initially
        head.next = tail;
        tail.prev = head;
    }
    // Get the value of a given key
    public int get(int key) {

        // If key does not exist in cache, return -1
        if (!map.containsKey(key)) {
            return -1;
        }

        // Get the Node directly using HashMap
        Node node = map.get(key);

        // Since this node is accessed,
        // move it to the head (MRU position)
        remove(node);
        insertToHead(node);
        // Return the value stored in the Node
        return node.value;
    }

    // Insert a new key-value pair or update an existing one
    public void put(int key, int value) {

        // Check if the key already exists
        if (map.containsKey(key)) {

            // Get the existing Node
            Node node = map.get(key);

            // Update its value
            node.value = value;
            // Move updated Node to the head
            // because it is now the most recently used
            remove(node);
            insertToHead(node);

        } else {

            // If cache is full, remove the least recently used Node
            if (map.size() == capacity) {

                // Node just before tail is the LRU Node
                Node lru = tail.prev;

                // Remove LRU Node from Doubly Linked List
                remove(lru);
                // Remove its key from HashMap
                map.remove(lru.key);
            }

            // Create a new Node
            Node newNode = new Node(key, value);
            // Store key and Node in HashMap
            map.put(key, newNode);

            // Insert new Node at the head (MRU position)
            insertToHead(newNode);
        }
    }

    // Remove a Node from the Doubly Linked List
    private void remove(Node node) {

        // Connect the previous Node to the next Node
        node.prev.next = node.next;
        // Connect the next Node to the previous Node
        node.next.prev = node.prev;
    }
    // Insert a Node just after the dummy head
    private void insertToHead(Node node) {

        // Connect new Node to the current first Node
        node.next = head.next;

        // Connect new Node to the dummy head
        node.prev = head;

        // Update previous pointer of the old first Node
        head.next.prev = node;

        // Make new Node the first Node
        head.next = node;
    }
    // Main method for testing in VS Code
    public static void main(String[] args) {
        // Create LRU Cache with capacity 2
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        // Access key 1, so it becomes MRU
        System.out.println(cache.get(1)); // Output: 1
        // Cache is full, so key 2 gets removed
        cache.put(3, 3);
        System.out.println(cache.get(2)); // Output: -1
        // Cache is full, so key 1 gets removed
        cache.put(4, 4);
        System.out.println(cache.get(1));
        System.out.println(cache.get(3)); 
        System.out.println(cache.get(4)); 
    }
}
