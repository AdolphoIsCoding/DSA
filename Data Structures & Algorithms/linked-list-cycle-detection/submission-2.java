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
    public boolean hasCycle(ListNode head) {
        ListNode fast = head; // A fast node that moves twice
        ListNode slow = head; // A slow node that moves once

        // Iterate until both fast and slow 
        while(fast.next != null && slow != null && fast.next.next != null) {
            fast = fast.next.next; // Fast: moves 2 nodes
            slow = slow.next; // Slow: moves 1 node
            
            // If fast and slow eventually meet then there is a cycle
            if(fast == slow) {
                return true;
            }
        }
        // Return false if there's no cycle
        return false;
    }
}
