class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] res=new int[nums.length];
        int k=nums.length-1;

        int left=0;
        int right=nums.length-1;

        while(left<=right && k>=0){
            int leftsq=nums[left]*nums[left];
            int rightsq=nums[right]*nums[right];

            if(rightsq>leftsq){
                res[k--]=rightsq;
                right--;
            }
            else{
                res[k--]=leftsq;
                left++;
            }
            
        }

        return res;
    }
}