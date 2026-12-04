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

    public int helper(TreeNode root, int maxVal) {

        if(root == null) return 0;

        int ct = 0;

        if(root.val >= maxVal) {
            ct = 1;
        }

        maxVal = Math.max(maxVal, root.val);

        int left = helper(root.left, maxVal);
        int right = helper(root.right, maxVal);

        return ct + left + right;
    }

    public int goodNodes(TreeNode root) {
        if(root == null) return 0;
        return helper(root, root.val);
    }
}
