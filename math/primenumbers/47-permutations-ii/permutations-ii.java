class Solution {
     static List<List<Integer>> res;
     static HashSet<List<Integer>> set;
    private static void swap(int[] nums,int i,int j){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }

    private static void solve(int i,int[] nums){

        if(i==nums.length){
            List<Integer> temp=new ArrayList<>();

            for(int a:nums){
                temp.add(a);
            }

            set.add(temp);
            return;
        }


        for(int j=i;j<nums.length;j++){
            if(j>i && nums[j]==nums[j-1]){
                continue;
            }
            

            //swap
            swap(nums,i,j);

            //explore
            solve(i+1,nums);

            //backtrack

            swap(nums,i,j);
        }
    }
    public List<List<Integer>> permuteUnique(int[] nums) {
        res=new ArrayList<>();
        set=new HashSet<>();

        solve(0,nums);

        for(List<Integer> a:set){
            res.add(a);
        }

        return res;
        
    }
}