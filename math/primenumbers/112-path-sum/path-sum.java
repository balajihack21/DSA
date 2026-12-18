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
    private static boolean dfs(TreeNode root, int target,int sum){
        

        if(root==null){
            return false;
        }
        
        sum+=root.val;

        
        if(root.left==null && root.right==null){
            return target==sum;
        }
        boolean left=dfs(root.left,target,sum);
        boolean right=dfs(root.right,target,sum);

        return left || right;
    }
    public boolean hasPathSum(TreeNode root, int targetSum) {

        return dfs(root,targetSum,0);
        
    }
}