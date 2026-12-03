class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=nums.length;

        int[] res=new int[2*n];

        int i=0;
        int j=0;

        while(i<n && j<res.length){
            if(i==n-1){
                res[j++]=nums[i];
                i=0;
            }
            else{
                res[j++]=nums[i];
            i++;
            }
            
        }

        return res;
        
    }
}