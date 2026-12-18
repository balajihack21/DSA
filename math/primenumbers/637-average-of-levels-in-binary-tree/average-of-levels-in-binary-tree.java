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
    public List<Double> averageOfLevels(TreeNode root) {
        List<Double> res=new ArrayList<>();

        if(root==null){
            return res;
        }


        Queue<TreeNode> q=new ArrayDeque<>();
        q.offer(root);


        while(!q.isEmpty()){


            int s=q.size();
            double sum=0;
           

            for(int i=0;i<s;i++){

                TreeNode v=q.poll();

                sum+=v.val;

                if(v.left!=null){
                    q.offer(v.left);
                }

                if(v.right!=null){
                    q.offer(v.right);
                }

            }
            
            
            res.add((double) sum/s);
        }

        return res;
    }
}