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
    public List<List<Integer>> levelOrder(TreeNode root) {
            List<List<Integer>> res=new ArrayList<>();

            if(root==null){
                return res;
            }

            Queue<TreeNode> q=new ArrayDeque<>();
            q.offer(root);

            while(!q.isEmpty()){
                List<Integer> curr=new ArrayList<>();

                int s=q.size();

                for(int i=0;i<s;i++){

                    TreeNode v=q.poll();
                    curr.add(v.val);

                    if(v.left!=null){
                        q.offer(v.left);
                    }

                    if(v.right!=null){
                        q.offer(v.right);
                    }
                }

                res.add(curr);

            }

        return res;
    }
}