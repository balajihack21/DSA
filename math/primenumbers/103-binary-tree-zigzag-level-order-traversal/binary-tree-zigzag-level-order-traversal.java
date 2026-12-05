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

    private static List<List<Integer>> bfs(TreeNode root , List<List<Integer>> res){

        if(root==null){
            return res;
        }


        Queue<TreeNode> q=new ArrayDeque<>();
        q.add(root);
        int level=0;

        while(!q.isEmpty()){
            List<Integer> temp=new ArrayList<>();

            int s=q.size();

            for(int i=0;i<s;i++){
                TreeNode curr=q.poll();

                if(level%2==0){
                    temp.add(curr.val);
                }
                else{
                    temp.add(0,curr.val);
                }

                if(curr.left!=null){
                    q.offer(curr.left);
                }

                if(curr.right!=null){
                    q.offer(curr.right);
                }
            }
            level++;

            res.add(temp);
        }

        return res;
    }
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> res=new ArrayList<>();

        return bfs(root,res);
    }
}