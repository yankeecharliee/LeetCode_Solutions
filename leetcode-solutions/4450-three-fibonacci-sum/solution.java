class Solution {
    public boolean threeFibonacciSum(int n) {
        int a=0;
        int b=1;
        int c=1;
       while(a+b+c<=n){
           if(a+b+c==n){
                   return true;
               }
           if(a+b+c<=n){
             a=b;
             b=c;
             c=a+c;
           }
       } 
        return  false;
    }
    
}
