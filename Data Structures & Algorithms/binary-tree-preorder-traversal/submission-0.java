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
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> output = new ArrayList<>();
        return preorderTraversal(root, output);
    }

    private List<Integer> preorderTraversal(TreeNode root, List<Integer> output) {
        if(root == null) {
            return output;
        }

        output.add(root.val);
        preorderTraversal(root.left, output);
        preorderTraversal(root.right, output);
        return output;
    }
}