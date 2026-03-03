class Solution {
public:
    vector<int> twoSum(vector<int>& nums, int target) {
        unordered_map<int, int> seen; // value -> index

        for (int i = 0; i < nums.size(); i++) {
            int complement = target - nums[i];

            // If complement already exists, return indices
            if (seen.find(complement) != seen.end()) {
                return {seen[complement], i};
            }

            // Store current number with its index
            seen[nums[i]] = i;
        }

        // Problem guarantees one solution, so we never reach here
        return {};

    }
};
