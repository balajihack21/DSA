class Solution {
    public double findMaxAverage(int[] nums, int k) {

        double max=Integer.MIN_VALUE;
        double sum=0;

        int left=0;

        for(int right=0;right<nums.length;right++){
            sum+=nums[right];

            if(right-left+1==k){
                double avg=sum/k;

                max=Math.max(max,avg);
                sum-=nums[left];
                left++;
            }
        }
        return max;
        
    }
}