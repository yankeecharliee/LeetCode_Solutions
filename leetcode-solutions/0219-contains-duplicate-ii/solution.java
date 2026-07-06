class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {
        for(int i=0;i<nums.length;i++){
            int j=0;
            while(j<=k){
                if(i+j<nums.length&&nums[i]==nums[i+j]&&i!=i+j){
                    return true;
                }
                j++;
            }
        }
        return false;
    }
}
