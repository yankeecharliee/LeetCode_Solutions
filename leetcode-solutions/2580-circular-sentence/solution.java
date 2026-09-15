class Solution {
    public boolean isCircularSentence(String s) {
        String[] arr=s.split(" ");
        for(int i=1;i<=arr.length;i++){
            if(i<arr.length&&arr[i-1].charAt(arr[i-1].length()-1)!=arr[i].charAt(0)){
                return false;
            }else if(i==arr.length){
                if(arr[0].charAt(0)!=arr[arr.length-1].charAt(arr[arr.length-1].length()-1)){
                    return false;
                }
            }
        }
        return true;
    }
}
