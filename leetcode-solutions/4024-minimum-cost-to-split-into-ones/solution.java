class Solution {
  int cost(int n){
        if(n<=2){
            return 1;
        }
        return (n-1)+cost(n-1);
    }
    public int minCost(int n) {
        Solution s=new Solution();
        if(n==1){
            return 0;
        }
        return s.cost(n);
    }
}
