/**
 * Pattern: Recursion on a linked list (reverse the rest, then fix my own arrow)
 * Insight: After the recursive call, head still points to the next node,
 *          so I can use head.next to reach it and flip its arrow back to me.
 * Time:  O(n) - one call per node, constant work in each
 * Space: O(n) - n calls paused on the call stack
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        // Base case: an empty list or a single node is already reversed.
        if (head == null || head.next == null) {
            return head;
        }

        // Reverse everything after head. newHead is the original last node.
        ListNode newHead = reverseList(head.next);

        // Make the node after head point back to head.
        head.next.next = head;

        // Cut head's old forward arrow so the list doesn't loop.
        head.next = null;

        // Pass the same newHead up through every call.
        return newHead;
    }
}