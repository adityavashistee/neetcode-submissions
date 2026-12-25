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
        if(p==q) {
            return p;
        }
        Stack<TreeNode> pNodeStack = new Stack<>();
        Stack<TreeNode> qNodeStack = new Stack<>();
        TreeNode temp = root;
        int i =0;
        while(temp.val != p.val) {
            // System.out.println(i++);
            pNodeStack.push(temp);
            if (p.val < temp.val) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }
        pNodeStack.push(temp);
        temp=root;

        while(temp.val != q.val) {
            qNodeStack.push(temp);
            if(q.val < temp.val) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }
        qNodeStack.push(temp);

        while(qNodeStack.size() != pNodeStack.size()) {
            if(pNodeStack.size() < qNodeStack.size()) {
                qNodeStack.pop();
            } else {
                pNodeStack.pop();
            }
        }

        // System.out.println(qNodeStack.size());
        // System.out.println(pNodeStack.size());

        while(!pNodeStack.isEmpty()) {
            TreeNode test = pNodeStack.pop();
            if(test == qNodeStack.pop()) {
                return test;
            }
        }
        return null;
        
    }
}
