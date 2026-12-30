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
    private ListNode findMid(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;
        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    private ListNode merge(ListNode first, ListNode second) {
        ListNode dummy = new ListNode(-1);
        if(first == null) return second;
        if(second == null) return first;
        ListNode ptr1 = first;
        ListNode ptr2 = second;
        ListNode ptr = dummy;
        while(ptr1 != null && ptr2 != null) {
            if(ptr1.val <= ptr2.val) {
                ptr.next = ptr1;
                ptr1 = ptr1.next;
            } else {
                ptr.next = ptr2;
                ptr2 = ptr2.next;
            }
            ptr = ptr.next;
        }
        if(ptr1 != null) {
            ptr.next = ptr1;
        } else {
            ptr.next = ptr2;
        }
        return dummy.next;
    }
    public ListNode sortList(ListNode head) {
       if(head == null || head.next == null) return head;
       ListNode mid = findMid(head);
       ListNode next = mid.next;
       mid.next = null;
       ListNode first = sortList(head);
       ListNode second = sortList(next);
       return merge(first, second);
    }
}