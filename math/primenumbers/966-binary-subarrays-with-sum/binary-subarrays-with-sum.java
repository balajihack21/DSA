class Solution {
    private static int atmost(int[] nums,int goal){
        if (goal < 0) return 0;
        int cnt=0;
        int temp=0;
        int left=0;

        for(int right=0;right<nums.length;right++){
            if(nums[right]==1){
                temp++;
            }

            while(temp>goal){

                if(nums[left]==1){
                    temp--;
                }
                left++;
            }

            cnt+=right-left+1;
        }

        return cnt;
    }
    public int numSubarraysWithSum(int[] nums, int goal) {
        return atmost(nums,goal)-atmost(nums,goal-1);
    }
}