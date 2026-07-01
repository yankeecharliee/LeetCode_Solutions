class Solution {
    public boolean isPowerOfThree(int n){
       if(n==1){
        return true;
       }
       else if(n<=0){
        return false;
       }
        Solution s=new Solution();
        if(n%3==0){
        return s.isPowerOfThree(n/3);}
        else return false;
    }
}
