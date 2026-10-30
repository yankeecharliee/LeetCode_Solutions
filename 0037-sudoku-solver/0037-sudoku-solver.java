class Solution {
    public void solveSudoku(char[][] board) {
        Print(board,0,0);
        for(int i = 0;i<board.length ;i++){
        for (int j = 0; j < board[0].length; j++) {
            System.out.print(board[i][j] + " ");
        }
        System.out.println();}
    }
    public static boolean Print(char[][] grid, int row, int col) {
        if(row==grid.length){
            return true;
        }
        if(col==grid.length){

            return Print(grid,row+1,0);
        }
            if(grid[row][col]!='.'){
                return Print(grid,row,col+1);
            }else{
                for(int val=1;val<=9;val++){
                    char ch=(char)(val+'0');
                    if(issafe(grid,row,col,ch)){
                        
                        grid[row][col]=ch;
                        boolean ans=Print(grid,row,col+1);
                        if(ans){
                            return ans;
                        }
                        grid[row][col]='.';
                    }
                }
            }
            return false;
    }
        private static boolean issafe(char[][] grid, int row, int col, char val){
            for(int i=0;i<grid.length; i++){
                if(grid[row][i]==val){
                    return false;
                }
            }
            for(int i=0;i<grid.length;i++){
                if(grid[i][col]==val){
                    return false;
                }
            }
            int r=row-row%3;
            int c=col-col%3;
            for(int i=r;i<r+3;i++){
                for(int j=c;j<c+3;j++){
                    if(grid[i][j]==val){
                        return false;
                    }
                }
            }
            return true;
        }
}