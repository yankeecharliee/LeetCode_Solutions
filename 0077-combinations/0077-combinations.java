class Solution {
    public List<List<Integer>> combine(int n, int k) {
        List<Integer> ll=new ArrayList<>();
        List<List<Integer>> lll=new ArrayList<>();
        Print( n, k,ll,lll,1);
        return lll;
    }
    public static void Print(int n, int k, List<Integer> ll, List<List<Integer>> lll,int idx){
        if(ll.size()==k){
            lll.add(new ArrayList<>(ll));
            return;
        }
       for(int i=idx;i<=n;i++){
        ll.add(i);
        Print(n,k,ll,lll,i+1);
        ll.remove(ll.size()-1);
       }
        
    }
}