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

class Solution {
    int count = 0;
    private void counter(TreeNode node, int max) {
        if (node == null) {
            return;
        }
        if (node.val >= max) {
            count++;
        }
        int m = Math.max(node.val, max);
        counter(node.left, m);
        counter(node.right, m);
    }
    public int goodNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        counter(root, root.val);
        return count;
    }
}
