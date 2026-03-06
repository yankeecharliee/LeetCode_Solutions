class Solution {
public:
    int countDigits(int num) {
        int count = 0;
        string s = to_string(num);  // convert number to string for easy digit access
        
        for (char c : s) {
            int digit = c - '0';    // convert char to int
            if (digit != 0 && num % digit == 0) {
                count++;
            }
        }
        
        return count;

    }
};
