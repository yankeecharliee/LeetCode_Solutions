class Solution {
    public int absDifference(int[] nums, int k) {
        int lar=0;
        int sam=0;
       Arrays.sort(nums);
       for(int i=0;i<k;i++){
        sam=nums[i]+sam;
       }
        for(int i=0;i<k;i++){
            lar=nums[nums.length-1-i]+lar;
        }
        
        return Math.abs(lar-sam);
    }
}
