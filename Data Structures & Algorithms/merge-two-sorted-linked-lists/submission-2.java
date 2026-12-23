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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // Create a new linked list
        ListNode newList = new ListNode(0);
        ListNode current = newList;

        // Stop until one of the list is null
        while(list1 != null && list2 != null) {
            // If value in list1 is smaller than list2 value then add it to newList
            if(list1.val < list2.val) {
                current.next = list1; // Set the new linked list to hae that value
                list1 = list1.next; // remove that value from list1
            } else {
                current.next = list2; // Same thing but for list2
                list2 = list2.next; // Same thing but for list2
            }
            current = current.next; // Move the current forward
        }

        // if the list1 is already null just add the remaining of list2
        if(list1 == null) {
            current.next = list2;
        } else {
            current.next = list1;
        }


        return newList.next;
    }
}