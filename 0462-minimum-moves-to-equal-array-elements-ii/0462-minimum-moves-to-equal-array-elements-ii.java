class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int mid=0+(nums.length-1)/2;
        int count=0;
        for(int i=0;i<nums.length;i++){
            count+=Math.abs(nums[i]-nums[mid]);
        }
        return count;
    }
}