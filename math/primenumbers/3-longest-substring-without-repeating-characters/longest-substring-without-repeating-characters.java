class Solution {
    public int lengthOfLongestSubstring(String s) {

        int max=Integer.MIN_VALUE;
        int[] arr=new int[128];

        int left=0;

        for(int right=0;right<s.length();right++){
            char ch=s.charAt(right);

            arr[ch]++;

            while(arr[ch]>1){

                char leftch=s.charAt(left);

                arr[leftch]--;
                left++;
            }

            max=Math.max(max,right-left+1);
        }

        return max==Integer.MIN_VALUE?0:max;
        
    }
}