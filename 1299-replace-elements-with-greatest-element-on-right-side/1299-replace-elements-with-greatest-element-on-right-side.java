class Solution {
    public int[] replaceElements(int[] arr) {
        int[] maxs=new int[arr.length];
        maxs[arr.length-1]=-1;
        for(int i=0;i<=arr.length-2;i++){
            if(maxs[arr.length-i-1]==-1){
                maxs[arr.length-i-2]=arr[arr.length-1];
            }
            else if(arr[arr.length-1-i]>maxs[arr.length-i-1]){
                maxs[arr.length-i-2]=arr[arr.length-1-i];
            }else{
                maxs[arr.length-2-i]=maxs[arr.length-i-1];
            }
        }
        return maxs;
    }
    
}