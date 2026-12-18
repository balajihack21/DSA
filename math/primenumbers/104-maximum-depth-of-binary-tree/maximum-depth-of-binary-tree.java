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
    public int maxDepth(TreeNode root) {

        int level=0;

        if(root==null){
            return level;
        }

        Queue<TreeNode> q=new ArrayDeque<>();

        q.offer(root);

        while(!q.isEmpty()){

            int s=q.size();

            for(int i=0;i<s;i++){

                TreeNode v=q.poll();

                if(v.left!=null){
                    q.offer(v.left);
                }

                if(v.right!=null){
                    q.offer(v.right);
                }
            }

            level++;
        }
        return level;
    }
}