class Solution {

    static List<List<Integer>> res;

    private static void solve(int i,int[] nums,int target,List<Integer> curr){

            if(target==0){
                res.add(new ArrayList<>(curr));
                return;
            }

            if(target<0){
                return;
            }

            if(i==nums.length){
                return;
            }


       for(int j=i;j<nums.length;j++){

                if(j>i && nums[j]==nums[j-1]){
                    continue;
                }
                curr.add(nums[j]);
                solve(j+1,nums,target-nums[j],curr);

                curr.remove(curr.size()-1);
       }

    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        res=new ArrayList<>();
        Arrays.sort(candidates);

        solve(0,candidates,target,new ArrayList<>());

        return res;
        
    }
}