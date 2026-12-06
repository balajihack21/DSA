class Solution {
    public int maxScore(int[] cardpoints, int k) {


        int[] leftsum=new int[k];
        int[] rightsum=new int[k];
        int n=cardpoints.length;
        leftsum[0]=cardpoints[0];
        rightsum[k-1]=cardpoints[n-1];


        for(int i=1;i<k;i++){
            leftsum[i]=leftsum[i-1]+cardpoints[i];
        }


        for(int i=k-2;i>=0;i--){
            rightsum[i]=rightsum[i+1]+cardpoints[n-(k-i)];
        }
        

        System.out.print(Arrays.toString(leftsum));
        System.out.print(Arrays.toString(rightsum));

         int max = Math.max(leftsum[k - 1], rightsum[0]);

        for (int i = 0; i < k - 1; i++) {
            max = Math.max(max, leftsum[i] + rightsum[i + 1]);
        }


        return max;
        
    }
}