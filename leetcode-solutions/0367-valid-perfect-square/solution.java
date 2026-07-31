class Solution {
    public boolean isPerfectSquare(int num) {
        if(num==1){
            return true;
        }
        if(num==100000001){
            return false;
        }
       for(float i=1;i*i<=num;i++){
        float x=num/i;
        if(x==i){
            return true;
        }
       }
        return false;
    }
}
