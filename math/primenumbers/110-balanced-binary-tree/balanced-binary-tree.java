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
    private static int height(TreeNode root){
        if(root==null){
            return 0;
        }

        int left=height(root.left);
        int right=height(root.right);

        return 1+Math.max(left,right);
    }
    public boolean isBalanced(TreeNode root) {
        if(root==null){
            return true;
        }

        int leftht=height(root.left);
        int rightht=height(root.right);

        return Math.abs(rightht-leftht)<=1 && isBalanced(root.left) && isBalanced(root.right);

    }
}