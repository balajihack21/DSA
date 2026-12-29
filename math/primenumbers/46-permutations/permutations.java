class Solution {

    static List<List<Integer>> res;

    private static void swap(int[] nums,int i,int j){

        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }

    private static void solve(int i,int[] nums){

        if(i==nums.length){
            List<Integer> s=new ArrayList<>();

            for(int a:nums){
                s.add(a);
            }

            res.add(s);

            return;
        }


        for(int j=i;j<nums.length;j++){

            //swap
            swap(nums,i,j);

            solve(i+1,nums);

            swap(nums,i,j);
        }
    }
    public List<List<Integer>> permute(int[] nums) {

        res=new ArrayList<>();

        solve(0,nums);

        return res;
        
    }
}