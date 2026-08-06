class Solution {
    public int smallestNumber(int n, int t) {
      boolean flag=true;
        while(flag){
            int k=n;
            int pro=1;
            while(k>0){
                int r=k%10;
                pro=pro*r;
                k=k/10;
            }
            if(pro%t==0){
                return n;
            }
           n++;
        }
        return n;
    }
}
