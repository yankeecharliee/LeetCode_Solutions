class Solution {
public:
    bool isPalindrome(int x) {
        

        if (x < 0) return false;

        int temp = x;
        long long sum = 0;

        while (x != 0) {
            int r = x % 10;
            x /= 10;
            sum = sum * 10 + r;
        }

        return temp == sum;
    }
};
