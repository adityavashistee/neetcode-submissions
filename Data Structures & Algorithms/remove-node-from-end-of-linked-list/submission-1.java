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
        ListNode temp = new ListNode(-1, head);
        for(int i=0; i<n ; i++) {
            head = head.next;
        }

        ListNode nodeToRemove = temp.next;
        while(head != null) {
            head = head.next;
            nodeToRemove = nodeToRemove.next;
        }
        head = temp;
        while(head.next != nodeToRemove) {
            head = head.next;
        }

        head.next = head.next.next;
        return temp.next;
    }
}
