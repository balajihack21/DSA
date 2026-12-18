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
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> res=new ArrayList<>();

        if(root==null){
            return res;
        }


        Queue<TreeNode> q=new ArrayDeque<>();

        q.offer(root);
        int level=0;


        while(!q.isEmpty()){
            List<Integer> temp=new ArrayList<>();

            int s=q.size();

            for(int i=0;i<s;i++){

                TreeNode v=q.poll();
                


                if(level%2==0){
                    temp.add(v.val);
                }else{
                    temp.add(0,v.val);
                }


                if(v.left!=null){
                    q.offer(v.left);
                }

                if(v.right!=null){
                    q.offer(v.right);
                }

                
            }

            res.add(temp);
            level++;

        }

        return res;
    }
}