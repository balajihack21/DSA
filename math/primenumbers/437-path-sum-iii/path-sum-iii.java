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

    static int cnt=0;

    private static void dfs(TreeNode root, int target,long sum){

        if(root==null){
            return;
        }

        sum+=root.val;

        if(sum==target){
            cnt++;
        }

        dfs(root.left,target,sum);
        dfs(root.right,target,sum);

    }
    private void traverse(TreeNode root, int target) {
        if (root == null) {
            return;
        }

        dfs(root, target, 0);

        traverse(root.left, target);
        traverse(root.right, target);
    }

    public int pathSum(TreeNode root, int targetSum) {
        cnt = 0;

        traverse(root, targetSum);

        return cnt;
    }
}