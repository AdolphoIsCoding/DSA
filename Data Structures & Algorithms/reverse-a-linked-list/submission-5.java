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
        ListNode current = head; // Set the current point to head
        ListNode prev = null; // Set prev to point to null

        while(current != null) {
            ListNode next = current.next; 
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }
}
