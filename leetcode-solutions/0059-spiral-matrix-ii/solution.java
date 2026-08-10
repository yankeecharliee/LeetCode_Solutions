class Solution {
    public int[][] generateMatrix(int n) {
        int right=n-1;
        int down=n-1;
        int up=0;
        int left=0;
        int count=1;
        int arr[][]=new int[n][n];
        while(count<=n*n){
            for(int i=left;i<=right;i++){
                arr[up][i]=count;
                count++;
            }
            up++;
            for(int i=up;i<=down;i++){
                arr[i][right]=count;
                count++;
            }
            right--;
            for(int i=right;i>=left;i--){
                arr[down][i]=count;
                count++;
            }
            down--;
            for(int i=down;i>=up;i--){
                arr[i][left]=count;
                count++;
            }
            left++;
       }
    return arr;
    }}

