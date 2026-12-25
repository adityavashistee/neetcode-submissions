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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> output = new ArrayList<>();
        return inorderTraversal(root, output);

    }

    private List<Integer> inorderTraversal(TreeNode root, List<Integer> output) {
        if(root == null) {
            return output;
        }
        inorderTraversal(root.left, output);
        output.add(root.val);
        inorderTraversal(root.right, output);
        return output;
    }
}