class Solution {
    public int minimumArea(int[][] arr) {
        int minr=Integer.MAX_VALUE;
        int minc=Integer.MAX_VALUE;
        int maxr=Integer.MIN_VALUE;
        int maxc=Integer.MIN_VALUE;
        int cr=0; int cc=0; int er=arr.length-1; int ec=arr[0].length-1;
        for(int i=cr;i<=er;i++){
            for(int j=cc;j<=ec;j++){
                if(arr[i][j]==1){
                minr=Math.min(minr,i);
                minc=Math.min(minc,j);
                maxr=Math.max(maxr,i);
                maxc=Math.max(maxc,j);
            }}
        }
        int area=(maxr-minr+1)*(maxc-minc+1);
        return area;
    }
}
