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
    public ListNode sortList(ListNode head) {
        // BaseCase: agar list khali hai ya sirf 1 node hai to wo already sorted hai
        if (head == null || head.next == null) {
            return head;
        }

        // S1: fast ko head.next se start kiya taaki slow first half ke last node par ruke
        // (agar fast head se start hota to chhoti lists mein clean split nahi ho pata)
        ListNode slow = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2nd half ka head slow.next hoga, aur slow.next = null karke dono lists ko tod diya
        ListNode mid = slow.next;
        slow.next = null;

        // S2: ab humare paas 2 alag lists hain, pehle dono ko recursively sort karenge
        ListNode left = sortList(head);
        ListNode right = sortList(mid);

        // S3: dono sorted lists ko merge karke naya sorted head return karenge
        return merge(left, right);
    }

    private ListNode merge(ListNode l1, ListNode l2) {
        // dummyNode aur temp pointer taaki merged list easily ban sake
        ListNode dummyNode = new ListNode(-1);
        ListNode temp = dummyNode;

        // jab tak dono lists mein nodes bache hain, chhota wala node jodo
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                temp.next = l1;
                l1 = l1.next;
            } else {
                temp.next = l2;
                l2 = l2.next;
            }
            temp = temp.next;
        }

        // agar l1 ya l2 mein koi bacha hua part hai to seedha end mein attach kardo
        if (l1 != null) {
            temp.next = l1;
        }
        if (l2 != null) {
            temp.next = l2;
        }

        // dummyNode ke aage wala node actual sorted head hai
        return dummyNode.next;
    }
}