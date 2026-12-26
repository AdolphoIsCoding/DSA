/*
 * Reverse Linked List (iterative)
 * Pattern: three pointers (prev, current, next) walking the list once
 * Insight: flip each node's arrow to point back at prev. Save next first
 *          so you don't lose the rest of the list.
 * Time: O(n)   Space: O(1)
 */
class Solution {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null;     // reversed part so far (starts empty)
        ListNode current = head;  // node being flipped

        while (current != null) {
            ListNode next = current.next; // save the rest before breaking the link
            current.next = prev;          // flip the arrow backward
            prev = current;               // reversed part now ends at current
            current = next;               // step forward
        }
        return prev; // current is null, so prev is the old tail = new head
    }
}