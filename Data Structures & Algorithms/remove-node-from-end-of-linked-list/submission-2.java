/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        // is it single linked list?
        // what is list node structure?
        // can i assume structure of the node like if it is single linked list
        // listNode {
        // int val;
        // listnode next;
        // }
        // size of the linked list?
        
        // test cases:
        // 1) list -> 1,2,3,4 n=2 then return 1,2,4
        // 2) list -> 1,2,3,4 n=4 then retun 2,3,4
        // 3) list -> 1, n=1 then return null
        // 4) list -> 1,2,3,4 n=1 then return 1,2,3
        // 5) list -> 1,2,3,4 n=0 then return 1,2,3,4

        // solution approaches:
        // 1) copy integer values into arraylist and create a linked list by removing (size-n)th node, TC:O(N), SC:O(N)
        // 2) use to pointers to find out the nth node from the end and remove it. return head if the removal of the node is not the head and return the appropriate one. TC:O(N), SC:O(1)
        // d,1,2,3,4, n=2
        //     f      n=0
        // s
        if (head == null || n <= 0) {
            return head;
        }
        ListNode dummy = new ListNode();
        dummy.next = head;
        ListNode slow = dummy;
        ListNode fast = dummy;
        while(n-- > 0) {
            fast = fast.next;
        }
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next;
        }
        ListNode temp = slow.next;
        slow.next = slow.next.next;
        temp.next = null;
        return dummy.next;
    }
}
