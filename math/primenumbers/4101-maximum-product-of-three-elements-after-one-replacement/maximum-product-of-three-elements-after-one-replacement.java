class Solution {
    public long maxProduct(int[] nums) {

        int  n=nums.length;
        Arrays.sort(nums);

        int a=nums[0];
        int b=nums[1];
        int c=nums[n-2];
        int d=nums[n-1];

        long first=(long)a*b*100000;
        long second=(long)c*d*100000;
        long third=(long)a*d*-100000;

        long max=0;

        max=Math.max(third,Math.max(first,second));

        return max;
    }
}