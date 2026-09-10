class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
         int si=0;
        int ei=0;
        int p=1;
        int ans=0;
        while(ei<nums.length){
            //window grow
            p=p*nums[ei];
            
            //window shrink
            while(p>=k&&si<=ei){
                p=p/nums[si];
                si++;
            }
            ans=ans+(ei-si+1);
            ei++;
        }
        return ans;
    }
}
