/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null) return null;
        Map<Node, Node> map = new HashMap<>();
        Node dummy = new Node(-1);
        Node prev = dummy;
        Node cur = head;
        while(cur != null) {
            Node temp = new Node(cur.val);
            prev.next = temp;
            prev = temp;
            map.put(cur, temp);
            cur = cur.next;
        }
        cur = head;
        while(cur != null) {
            Node copyNode = map.get(cur);
            copyNode.random = map.get(cur.random);
            cur = cur.next;
        }
        return dummy.next;
    }
}
