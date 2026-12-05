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

    private static List<Double> bfs(TreeNode root ,List<Double> res){

        if(root==null){
            return res;
        }


        Queue<TreeNode> q=new ArrayDeque<>();

        q.add(root);

        while(!q.isEmpty()){
            
            int s=q.size();
            long sum=0;


            for(int i=0;i<s;i++){

                TreeNode curr=q.poll();

                sum+=curr.val;

                if(curr.left!=null){
                    q.offer(curr.left);
                }
                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }

            res.add((double)sum/s);
        }

        return res;
    }
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> res=new ArrayList<>();

        return bfs(root,res);
    }
}