class Solution {

    private static int solve(int[][] grid,int i,int j,int m,int n){


        if(i<0 || j<0 || i>=m || j>=n ||grid[i][j] == 0){
            return 0;
        }

        int val=grid[i][j];

        grid[i][j]=0;

        //up
        int up=solve(grid,i+1,j,m,n);

        //down
        int down=solve(grid,i-1,j,m,n);

        //left
        int left=solve(grid,i,j-1,m,n);

        //right
        int right=solve(grid,i,j+1,m,n);

        grid[i][j]=val;

        return val+Math.max(Math.max(up,down),Math.max(left,right));


    }
    public int getMaximumGold(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        int max=0;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(grid[i][j]!=0){
                    max=Math.max(max,solve(grid,i,j,m,n));
                }
            }
        }

        return max;
        
    }
}