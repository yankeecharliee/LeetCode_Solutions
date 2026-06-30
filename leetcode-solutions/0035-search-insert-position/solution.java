class Solution {
    public int searchInsert(int[] nums, int target) {
        int g=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]>=target){
               g=i;
               break;
            }
           else if(target>nums[nums.length-1]){
            g=nums.length;
           } 
        }
       return g;
    }
}
