class Solution {
    public boolean isPowerOfFour(int n) {
        if(n==1){
        return true;
       }
       else if(n<=0){
        return false;
       }
        Solution s=new Solution();
        if(n%4==0){
        return s.isPowerOfFour(n/4);}
        else return false;
    }
}
