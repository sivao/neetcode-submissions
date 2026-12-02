class MinStack {

    Node head;

    public MinStack() {
    }
    
    public void push(int val) {
        int min = head == null ? val : Math.min(val, head.min);
        Node node = new Node(val, min);
        node.next = head;
        head = node;
    }
    
    public void pop() {
        if(head == null) return;
        head = head.next;
    }
    
    public int top() {
        if(head == null) return -1;
        return head.val;
    }
    
    public int getMin() {
        if(head == null) return -1;
        return head.min;
    }
}

class Node {
    int val;
    Node next;
    int min;

    Node(int val, int min) {
        this.val = val;
        this.min = min;
    }
}
