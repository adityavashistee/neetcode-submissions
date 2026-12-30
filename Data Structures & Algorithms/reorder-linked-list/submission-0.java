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
        if(head == null || head.next == null || head.next.next ==null) 
            return;
        ListNode one = head;
        ListNode two = head;
        while(two.next != null && two.next.next != null) {
            one = one.next;
            two = two.next.next;
        }
        // System.out.println(one.val);
        two = one.next;
        one.next = null;

        two = reverse(two);
        merge(head, two);
        // printList(head);
        // printList(two);

    }

    private ListNode reverse(ListNode head) {
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null) {
            ListNode temp = curr;
            curr = curr.next;
            temp.next = prev;
            prev = temp;
        }
        return prev;
    }

    private void printList(ListNode head) {
        while(head!=null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println("/////");
    }

    private void merge(ListNode head, ListNode two) {
        while(head != null && two!=null) {
            ListNode temp = head;
            head = head.next;
            temp.next = two;
            temp = two;
            two = two.next;
            temp.next = head;

        }
    }
}
