/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

// Node aur uska level-wise index store karne ke liye helper class
class Pair {
    TreeNode node;
    int num;

    Pair(TreeNode _node, int _num) {
        num = _num;
        node = _node;
    }
}

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        // Agar tree empty hai toh width 0 hogi
        if (root == null) return 0;

        int ans = 0; // Maximum width track karne ke liye
        Queue<Pair> q = new LinkedList<>(); // Level-order traversal (BFS) ke liye queue
        q.offer(new Pair(root, 0)); // Root node ko index 0 ke saath queue mein daalo

        while (!q.isEmpty()) {
            int size = q.size(); // Current level mein kitne nodes hain
            int mmin = q.peek().num; // Is level ka sabse chhota (leftmost) index, overflow rokne ke liye
            int first = 0, last = 0; // Level ke pehle aur aakhri node ka normalized index

            for (int i = 0; i < size; i++) {
                int cur_id = q.peek().num - mmin; // Index ko 0 se reset karo taaki 2*id overflow na ho
                TreeNode node = q.peek().node; // Current node nikalo
                q.poll(); // Queue se remove karo

                if (i == 0)
                    first = cur_id; // Level ke sabse left node ka index save karo
                if (i == size - 1)
                    last = cur_id; // Level ke sabse right node ka index save karo

                if (node.left != null)
                    q.offer(new Pair(node.left, cur_id * 2 + 1)); // Left child ko (2*id + 1) index ke saath daalo
                if (node.right != null)
                    q.offer(new Pair(node.right, cur_id * 2 + 2)); // Right child ko (2*id + 2) index ke saath daalo
            }

            ans = Math.max(ans, last - first + 1); // Current level ki width calculate karke max update karo
        }

        return ans; // Final maximum width return karo
    }
}