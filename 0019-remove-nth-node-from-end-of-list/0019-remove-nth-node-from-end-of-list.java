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
        ListNode temp = head;
        int size = 0;
        // initially we will find the size of the LL
        while (temp != null) {
            temp = temp.next;
            size++;
        }

        // BaseCase
        if (n == size) {
            return head.next; // hum head ko hi delet kardege
        }
        // traversing coz humko delete karne waale ek ele ke piche pouchna hia
        ListNode prev = head;
        for (int i = 0; i < size - n-1; i++) {
            prev = prev.next;
        }

        // Delete the nth node from the end
        prev.next = prev.next.next;

        return head;
    }
}