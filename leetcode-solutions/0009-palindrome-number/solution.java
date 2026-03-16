class Solution {
    public boolean isPalindrome(int x) {
        int num=0;
        int numo=x;
        if(x<0){
            return false;
        }
        while(x!=0){
            int r=x%10;
            num=10*num+r;
            x=x/10;
        }
        return num==numo;
    }
}
