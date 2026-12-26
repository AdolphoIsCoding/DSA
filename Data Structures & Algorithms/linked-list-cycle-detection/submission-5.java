/*
 * Linked List Cycle
 * Pattern: fast & slow pointers (Floyd's cycle detection)
 * Insight: fast moves 2, slow moves 1. If there's a cycle, fast laps slow
 *          and they meet. If not, fast hits null and the loop ends.
 * Time: O(n)   Space: O(1)
 */
class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head; // moves 1 step at a time
        ListNode fast = head; // moves 2 steps at a time

        // fast != null handles an empty list or an even-length end;
        // fast.next != null makes fast.next.next safe
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true; // fast caught up to slow: there's a cycle
            }
        }
        return false; // fast reached the end: no cycle
    }
}