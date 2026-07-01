class Solution {
    public boolean isHappy(int n) {
        int result=0;
        while(n>0){
           int r=n%10;
            n=n/10;
            result=r*r+result;
        }
        if(result<7&&result>1||result==0){
            return false;
        }
        else if(result==1){
            return true;
        }
        
        return isHappy(result);
      
    }
}
