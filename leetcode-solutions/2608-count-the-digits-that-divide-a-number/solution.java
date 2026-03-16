class Solution {
    public int countDigits(int num) {
        int count = 0;
        int temp = num;

        while (temp > 0) {
            int digit = temp % 10;   // extract last digit
            if (digit != 0 && num % digit == 0) {
                count++;
            }
            temp /= 10;              // remove last digit
        }

        return count;

    }
}
