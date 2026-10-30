class Solution {
    public List<List<String>> solveNQueens(int n) {
        boolean[][] board=new boolean[n][n];
        List<String> ll=new ArrayList<>();
        List<List<String>> lll=new ArrayList<>();
         print(board,n,0,ll,lll);
        return lll;
    }
    public static void print(boolean[][] board, int n, int row, List<String> ll, List<List<String>> lll){
        if(row==board.length){
            lll.add(new ArrayList<>(ll));
            return;
        }
        
        for(int i=0;i<board.length;i++){

            if(issafe(board,row,i)){
                board[row][i]=true;
                StringBuilder s=new StringBuilder();
                for(int j=0;j<board.length;j++){
               if(board[row][j]){
                s.append("Q");
               }else{
                s.append(".");
               }}
               ll.add(s.toString());
                
                print(board,n-1,row+1,ll,lll);
                ll.remove(ll.size()-1);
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