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
    public void reorderList(ListNode head) {
        // node structure?
        // length of linked list?
        // 
        // test cases - 
        // 1) input : [0, 1, 2, 3, 4, 5, 6], output: [0, 6, 1, 5, 2, 4, 3]
        // 2) input : [0, 1, 2, 4, 5, 6], output: [0, 6, 1, 5, 2, 4]
        // edge cases
        // 3) input : [], output: []
        // 4) input : [0], output: [0]
        // 5) input : [0, 1], output: [0, 1]

        // solution approach:
        // 1) take all the elements into array list. use two pointers to point 1st and last element of the array list. update the values of the list. TC: O(N), SC: O(N)
        // 2) cut the linked list in the middle and reverse the second. Join the second list in the first one in alternate places.TC: O(N), SC: O(1)
        // 
        if(head == null || head.next == null) return;
        ListNode slow = head;
        ListNode fast = head;
        // this condition is to split the list N/2 lengths in even length, N/2+1 length for the first one in odd scenario.
        while(fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        System.out.println(slow.val);
        if(slow.next == null) return;
        ListNode secondHead = slow.next;
        slow.next = null;
        // 2,4,6,8,10
        // 2,4,6
        // 10,8
        ListNode reverseHead = reverse(secondHead);
        ListNode cur = reverseHead;
        slow = head;
        while(cur != null) {
            ListNode next = slow.next;
            slow.next = cur;
            cur = cur.next;
            slow.next.next = next;
            slow = next;
        }
    }

    private ListNode reverse(ListNode head) {
        if(head == null) return null;
        ListNode cur = head;
        ListNode prev = null;
        while(cur != null) {
            ListNode next = cur.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }
        return prev;
    }
}
