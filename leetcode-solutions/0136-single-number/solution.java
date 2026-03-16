class Solution {
    public int singleNumber(int[] nums) {
         Arrays.sort(nums); // sort the array first

        // Check pairs
        for (int i = 0; i < nums.length - 1; i += 2) {
            if (nums[i] != nums[i + 1]) {
                return nums[i]; // found the unpaired element
            }
        }

        // If all pairs matched, the last element is the single one
        return nums[nums.length - 1];


    }
}
