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
    public ListNode reverseList(ListNode head) {
        // Base-case: stop when we're at the end of the linked list.
        if (head == null || head.next == null) {
            return head;
        }

        // Recursive call: Keep calling until we reach the base-case.
        ListNode newHead = reverseList(head.next);

        // Make the newHead point to the head
        head.next.next = head;

        // Set the head point to null
        head.next = null;

        // Return the new linked list so far.
        return newHead;
    }
}
