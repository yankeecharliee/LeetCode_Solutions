class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
       int []arr=new int[matrix.length*matrix[0].length];
        int rows=matrix.length;
        int cols=matrix[0].length;
        int minrows=0;
        int maxrows=matrix.length;
        int mincols=0;
        int maxcols=matrix[0].length;
        int a=0;
        while(a<rows*cols){
            if (minrows < maxrows){
            for(int j=mincols;j<maxcols;j++){
            arr[a]=matrix[minrows][j];
            a++;
            }}
        minrows++;
        if (mincols < maxcols) {

        for(int k=minrows;k<maxrows;k++){
            arr[a]=matrix[k][maxcols-1];
            a++;
        }}
        maxcols--;
        if (minrows < maxrows) {

        for(int m=maxcols-1;m>=mincols;m--){
            arr[a]=matrix[maxrows-1][m];
            a++;
        }}
        maxrows--;
        if (mincols < maxcols) {

        for(int n=maxrows-1;n>=minrows;n--){
            arr[a]=matrix[n][mincols];
            a++;
        }}
        mincols++;
        }
        List<Integer> result = new ArrayList<>();
        for (int num : arr) {
            result.add(num);
        }
        return result;

    }
}
