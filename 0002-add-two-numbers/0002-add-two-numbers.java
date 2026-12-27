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
        ListNode dummy = new ListNode(-1);
        if(l1 == null) return l2;
        if(l2 == null) return l1;
        ListNode ptr1 = l1;
        ListNode ptr2 = l2;
        int carry = 0;
        ListNode lastNode = dummy;
        while(ptr1 != null && ptr2 != null) {
            int sum = ptr1.val + ptr2.val;
            sum += carry;
            carry = sum / 10;
            if(sum >= 10) sum = sum%10;
            ListNode newNode = new ListNode(sum);
            lastNode.next = newNode;
            lastNode = newNode;

            ptr1 = ptr1.next;
            ptr2 = ptr2.next;
        }
        while(ptr1 != null) {
            int sum = carry + ptr1.val;
            carry = sum/10;
            if(sum >= 10) sum = sum%10;
            ListNode newNode = new ListNode(sum);
            lastNode.next = newNode;
            lastNode = newNode;
            ptr1 = ptr1.next; 
        }
        while(ptr2 != null) {
            int sum = carry + ptr2.val;
            carry = sum/10;
            if(sum >= 10) sum = sum%10;
            ListNode newNode = new ListNode(sum);
            lastNode.next = newNode;
            lastNode = newNode;
            ptr2 = ptr2.next;
        }
        if(carry > 0) {
            ListNode temp = new ListNode(carry);
            lastNode.next = temp;
        }
        return dummy.next;
    }
}