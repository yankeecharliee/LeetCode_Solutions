class Solution {
public:
    vector<int> numberGame(vector<int>& nums) {
        // Step 1: Sort nums so Alice and Bob always remove the minimum
        sort(nums.begin(), nums.end());

        // Step 2: Prepare result array
        vector<int> arr;
        int n = nums.size();

        // Step 3: Simulate the game
        for (int i = 0; i < n; i += 2) {
            // Alice removes nums[i], Bob removes nums[i+1]
            int aliceRemoved = nums[i];
            int bobRemoved = nums[i + 1];

            // Bob appends first, then Alice
            arr.push_back(bobRemoved);
            arr.push_back(aliceRemoved);
        }

        return arr;

    }
};
