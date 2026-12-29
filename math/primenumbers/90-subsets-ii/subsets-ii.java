class Solution {

    static List<List<Integer>> res;

    private static void solve(int i,int[] nums,List<Integer> curr){

            res.add(new ArrayList<>(curr));


       for(int j=i;j<nums.length;j++){

                if(j>i && nums[j]==nums[j-1]){
                    continue;
                }
                curr.add(nums[j]);
                solve(j+1,nums,curr);

                curr.remove(curr.size()-1);
       }

    }
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        res=new ArrayList<>();

        Arrays.sort(nums);

        solve(0,nums,new ArrayList<>());

        return res;
    }
}