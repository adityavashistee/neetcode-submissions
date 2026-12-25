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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        TreeNode curr = root;
        int pVal = p.val;
        int qVal = q.val;
        while(curr != null) {
            int currVal = curr.val;
            if (currVal > pVal && currVal > qVal) {
                curr = curr.left;
            } else if (currVal < pVal && currVal < qVal) {
                curr = curr.right;
            } else {
                return curr;
            }
        }
        return curr;
    }
}
