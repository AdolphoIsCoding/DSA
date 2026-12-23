/*
 * Merge Two Sorted Lists
 * Pattern: newList head + current pointer (relink existing nodes)
 * Insight: always attach the smaller front node to the current, then advance that list.
 *          When one list runs out, attach the rest of the other. It's already sorted.
 * Time: O(n + m)   Space: O(1), nodes are relinked, not copied
 */
class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode newList = new ListNode(0); // placeholder head so there's no empty-list special case
        ListNode current = newList;            // last node of the merged list so far

        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                current.next = list1;   // attach the smaller node
                list1 = list1.next;  // advance list1
            } else {
                current.next = list2;
                list2 = list2.next;
            }
            current = current.next;        // move current to the node just attached
        }

        // one list is empty; attach whatever is left of the other
        if(list1 == null) {
            current.next = list2;
        } else {
            current.next = list1;
        }

        return newList.next;           // skip the placeholder
    }
}