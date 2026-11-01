class Solution {
    public boolean exist(char[][] board, String word) {
        boolean[][] flag=new boolean[board.length][board[0].length];
        boolean ans=false;
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){

        if( Look(board, word, 0,i,j,flag)){
            return true;
        }
    }}
    return false;}

    public static boolean Look(char[][] board, String word, int n, int row, int col,boolean[][] flag ) {
        if (n == word.length()) {
            return true;
        }
        if(row<0||col<0||row>board.length-1||col>board[0].length-1||flag[row][col]==true){
            return false;
        }if(board[row][col]!=word.charAt(n)){
            return false;
        }
      
            flag[row][col] = true;

        boolean ans =
            Look(board, word, n + 1, row, col + 1, flag) ||
            Look(board, word, n + 1, row + 1, col, flag) ||
            Look(board, word, n + 1, row, col - 1, flag) ||
            Look(board, word, n + 1, row - 1, col, flag);

        flag[row][col] = false;

        return ans;
}}