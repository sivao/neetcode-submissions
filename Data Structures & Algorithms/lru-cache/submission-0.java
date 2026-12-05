class LRUCache {

    Node head;
    Map<Integer, Node> keyMap = new HashMap<>();
    int capacity;

    public LRUCache(int capacity) {
        head = new Node();
        head.next = head;
        head.prev = head;
        this.capacity = capacity;
    }
    
    public int get(int key) {
        if(!keyMap.containsKey(key)) return -1;
        Node node = keyMap.get(key);
        remove(node);
        addFirst(node);
        return node.value;
    }
    
    public void put(int key, int value) {
        if(keyMap.containsKey(key)) {
            // disconnect the node from the list and put it after the head
            Node node = keyMap.get(key);
            node.value = value;
            remove(node);
            addFirst(node);
        } else {
            // System.out.println(keyMap.size() + ", capacity="+capacity);
            // (2,20) -> (3,30)
            if(keyMap.size() == capacity) {
                Node removedNode = removeLast();
                keyMap.remove(removedNode.key);
            }
            // put it after the head
            Node node = new Node(key, value);
            addFirst(node);
            keyMap.put(key, node);
        }
    }

    private Node removeLast() {
        Node temp = head.next;
        // System.out.println("list => ");
        // while(temp != head) {
        //     System.out.print(temp.key + " -> ");
        // }
        // System.out.println();
        if(head.next == head) return null;
        Node lastNode = head.prev;
        lastNode.prev.next = head;
        head.prev = lastNode.prev;
        lastNode.next = null;
        lastNode.prev = null;
        // System.out.println(lastNode.key);
        return lastNode;
    }

    private Node remove(Node node) {
        if(head.next == head) return null;
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.next = null;
        node.prev = null;
        return node;
    }

    private void addFirst(Node node) {
        node.next = head.next;
        head.next.prev = node;
        node.prev = head;
        head.next = node;
    }

    // clarifying questions?
    // what are the methods it should support?
    // 1) get, 2) put
    // what is the key and value the cache should support?
    // what value get() method should return if the key is not present in cache?

    // solution approach:
    // 1) double linked list, 
    // get() -> O(1), put -> O(1), SC: O(N)
}

class Node {
    int key;
    int value;
    
    Node next;
    Node prev;
    
    Node() {
    }

    Node(int key, int value) {
        this.key = key;
        this.value = value;
    }
}