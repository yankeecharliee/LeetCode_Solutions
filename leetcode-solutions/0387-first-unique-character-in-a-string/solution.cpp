class Solution {
public:
    int firstUniqChar(string s) {
vector<int> freq(26, 0);
        for (char c : s) {
            freq[c - 'a']++;
        }

        // Step 2: Find the first character with frequency 1
        for (int i = 0; i < s.size(); i++) {
            if (freq[s[i] - 'a'] == 1) {
                return i;
            }
        }

        // Step 3: If no unique character found
        return -1;
    }

};
       
