class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<Integer> ll=new ArrayList<>();
        List<List<Integer>> lll=new ArrayList<>();
        Comb(nums,ll,lll,0);
        return lll;
    }
    public static void Comb(int[] nums,List<Integer> ll , List<List<Integer>> lll,int k){
        if(k==nums.length){
            lll.add(new ArrayList<>(ll));
            return;
        }
       
            Comb(nums,ll,lll,k+1);
            ll.add(nums[k]);
            Comb(nums,ll,lll,k+1);
            ll.remove(ll.size()-1);
        
        }
    }
