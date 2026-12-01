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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        // is the list single linked list?
        // can i assume listnode as below?
        // listnode {
        // int val;
        // listnode next;
        // }
        // what is the size of the list? is it 20 max?
        // 
        // test cases:
        // 1) l1 =[1], l2=[2], output=[3]
        // 2) l1 =[8], l2=[2], output=[1,0]
        // 3) l1 =[], l2=[2], output=[2]
        // 4) l1 =[1], l2=[], output=[1]
        // 
        // solution approaches:
        // 1) sum both the nodes and store it into integer variable. Form response list and return. TC:O(N), SC: O(1)
        // 2) sum each node and store into response list, if the sum is more than or equal to 10 then add carry in next summation of the nodes. TC: O(N), SC:O(1)
        // but the second approach is better as it is a single pass

        if(l1 == null) return l2;
        if(l2 == null) return l1;
        ListNode dummy = new ListNode();
        ListNode cur = dummy;
        int carry = 0;
        while(l1 != null || l2 != null || carry != 0) {
            int digit1 = (l1 != null ? l1.val : 0);
            int digit2 = (l2 != null ? l2.val : 0);

            int sum = digit1 + digit2 + carry;
            cur.next = new ListNode(sum % 10);
            carry = sum / 10;

            cur = cur.next;
            if(l1 != null)
                l1 = l1.next;
            if(l2 != null)
                l2 = l2.next;
        }
        return dummy.next;
    }
}
