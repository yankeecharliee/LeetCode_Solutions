class Solution {
    public boolean isPowerOfTwo(int n) {
        if (n <= 0) return false;  // negative numbers and 0 are not powers of two
        
        while (n % 2 == 0) {
            n /= 2;
        }
        
        return n == 1;

    }
}
