class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int si=0;
        int ei=0;
        int pro=1;
        int count=0;
        while(ei<nums.length){
            pro=pro*nums[ei];
            while(pro>=k&&si<=ei){
                pro=pro/nums[si];
                si++;
            }
            count=count+(ei-si+1); //important formula
            ei++;
        }
        return count;
    }
}