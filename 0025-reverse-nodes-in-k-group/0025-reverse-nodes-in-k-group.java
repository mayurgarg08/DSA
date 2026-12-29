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
    private ListNode reverseLL(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while(curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head == null || k == 1) return head;
        ListNode curr = head;
        ListNode temp = curr;
        ListNode prev = null;
        ListNode newHead = null;
        
        while(curr != null) {
          int count = 1;
          while(count < k && curr != null) {
            count++;
            curr = curr.next;
          }
          if(curr == null) break;

          ListNode next = curr.next;
          curr.next = null;
          ListNode reversedHead = reverseLL(temp);
          if(newHead == null) {
            newHead = reversedHead;
          } else {
            prev.next = reversedHead;
          }
          temp.next = next;
          prev = temp;
          temp = next;
          curr = next;
        }
        return newHead;
    }
}