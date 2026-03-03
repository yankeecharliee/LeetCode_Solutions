class Solution {
public:
    bool checkIfPangram(string sentence) {
         // Step 1: Track which letters appear
        vector<bool> seen(26, false);

        for (char c : sentence) {
            seen[c - 'a'] = true;
        }

        // Step 2: Verify all 26 letters are present
        for (bool present : seen) {
            if (!present) return false;
        }

        return true;

    }
};
