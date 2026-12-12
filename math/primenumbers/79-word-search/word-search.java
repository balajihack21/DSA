class Solution {
    private static boolean solve(int index,char[][] board,String word,int row,int col,int m,int n){
        if(index==word.length()){
            return true;
        }

        if(col<0 || row<0 || col>=n || row>=m ){
            return false;
        }

        

        
                

                if(board[row][col]!='#' && board[row][col]==word.charAt(index)){
                    char original=board[row][col];
                    board[row][col]='#';
                    boolean up=solve(index+1,board,word,row-1,col,m,n);
                    boolean down=solve(index+1,board,word,row+1,col,m,n);
                    boolean left=solve(index+1,board,word,row,col-1,m,n);
                    boolean right=solve(index+1,board,word,row,col+1,m,n);
                            board[row][col]=original;

                    return up || down || left || right;
                }

        
        return false;

    }

    public boolean exist(char[][] board, String word) {

        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (solve(0, board, word, i, j, m, n)) {
                    return true;
                }
            }
        }
        return false;
    }
}