class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
         List<List<Integer>> lll=new ArrayList<>();
        List<Integer> ll=new ArrayList<>();
        Combination(candidates,target,ll,0,lll);
      return lll;
    }
    public static void Combination(int[] coin,int amount,List<Integer> ll,int idx,List<List<Integer>> lll){
        if(amount==0){
           lll.add(new ArrayList<>(ll));
            return;
        }
        for(int i=idx;i<coin.length;i++){
            if(amount>=coin[i]){
                //amount-coin[i];
                ll.add(coin[i]);
                Combination(coin,amount-coin[i], ll,i,lll);
                //amount+=coin;
                ll.remove(ll.size()-1);
            }
        }
    }
}