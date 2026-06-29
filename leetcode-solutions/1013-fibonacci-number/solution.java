class Solution {
    int fibo(int n){
        if(n==0){
            return 0;
        }
       else if(n<=2){
            return 1;
        }

        return fibo(n-1)+fibo(n-2);
    }
    public int fib(int n) {
        Solution s=new Solution();
       return s.fibo(n);
    }
}
