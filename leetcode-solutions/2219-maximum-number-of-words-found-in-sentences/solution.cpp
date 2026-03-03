class Solution {
public:
    int mostWordsFound(vector<string>& sentences) {
        int maxWords = 0;

        for (string& s : sentences) {
            // Count spaces in the sentence
            int spaces = 0;
            for (char c : s) {
                if (c == ' ') spaces++;
            }
            // Words = spaces + 1
            int words = spaces + 1;
            maxWords = max(maxWords, words);
        }

        return maxWords;
    }

    
};
