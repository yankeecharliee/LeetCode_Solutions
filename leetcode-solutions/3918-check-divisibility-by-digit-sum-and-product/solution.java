class Solution {
    public boolean checkDivisibility(int n) {
        int sum=0;
        int pro=1;
        int k=n;
        while(n>0){
            int r=n%10;
            sum=sum+r;
            pro=pro*r;
            n=n/10;
        }
        int sum1=sum+pro;
        return k%sum1==0;
    }
}
