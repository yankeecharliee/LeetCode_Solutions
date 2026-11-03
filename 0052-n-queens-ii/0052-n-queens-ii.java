class Solution {
    public int totalNQueens(int n) {
        boolean[][] board=new boolean[n][n];
        List<Integer> ll=new ArrayList<>();
       int count=0;
         print(board,n,0,ll);
         for(int b:ll){
            count+=b;
         }
        return count;
    }
    public static void print(boolean[][] board, int n, int row, List<Integer> ll){
        if(row==board.length){
            ll.add(1);
            return;
        }
        
        for(int i=0;i<board.length;i++){

            if(issafe(board,row,i)){
                 board[row][i]=true;;
                print(board,n-1,row+1,ll);
                board[row][i]=false;
            }
        }
    }
    public static boolean issafe(boolean[][] board,int row, int col){
        int r=row;
        while(r>=0){
            if(board[r][col]){
                return false;
            }
            r--;
        }

        r=row;
        int c=col;
        while(r>=0&&c>=0){
            if(board[r][c]){
                return false;
            }
            r--;
            c--;
        }
        r=row;
        c=col;
        while(r>=0&&c<board.length){
            if(board[r][c]){
                return false;
            }
            r--;
            c++;

        }
        return true;
    }
}