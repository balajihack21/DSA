class Solution {

    private static boolean solve(char[][] grid,String word, int i, int j, int m, int n,int k){

        if(k==word.length()){
            return true;
        }

        if(i<0 || j<0 || i>=m || j>=n ||grid[i][j] == '#'){
            return false;
        }


        if(grid[i][j] != '#' && grid[i][j]==word.charAt(k)){
            char val=grid[i][j];
            grid[i][j]='#';

            boolean up=solve(grid,word,i-1,j,m,n,k+1);
            boolean down=solve(grid,word,i+1,j,m,n,k+1);
            boolean left=solve(grid,word,i,j-1,m,n,k+1);
            boolean right=solve(grid,word,i,j+1,m,n,k+1);
            grid[i][j]=val;

            return up || down || left || right; 
        }

        return false;
    }
    public boolean exist(char[][] board, String word) {
        int m=board.length;
        int n=board[0].length;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(solve(board,word,i,j,m,n,0)){
                    return true;
                }
            }
        }

        return false;
        
    }
}