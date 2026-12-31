class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        int j=mat.length-1;

        for(int i=0;i<mat.length;i++){
            sum+=mat[i][i];
            sum+=mat[i][j--];
        }

        
        System.out.print(sum);
        if(mat.length%2!=0){
            return sum-(mat[mat.length/2][mat.length/2]);
        }
        return sum;
        
    }
}