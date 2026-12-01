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
    public ListNode rotateRight(ListNode head, int k) {
        ListNode tail = head;
        int len = 1;
        // base case
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        // ye karke hum last node tak pouch gai and length bhi calculate hogaya
        while (tail.next != null) {
            len++;
            tail = tail.next;
        }

        if (k % len == 0) {
            return head;
        }
        // agar k> len hai to humko chota value miljarga 
        k = k % len;

        ListNode temp = head;
        int counter = 1;
        // last node ko last waaale ke sath connext kardiye
        tail.next = temp;

        // now hum temp ko leke gai len - k  tak coz usko null karna hai
        while (counter != len - k) {
            temp = temp.next;
            counter++;
        }
        head = temp.next; // temp ke aage wale ele ko head dediya n then temp ke nxt me null daldege
        temp.next = null; // now temp waale varaible ko hum null kardiye

        return head;

    }
}