class Solution {
    public String shortestPalindrome(String s) {
        String rev = reverseString(s);
        String combo = s + "#" + rev;
        int[] lps = new int[combo.length()];
        for (int i = 1; i < combo.length(); i++) {
            int len = lps[i - 1];
            while (len > 0 && combo.charAt(i) != combo.charAt(len)) {
                len = lps[len - 1];
            }
            if (combo.charAt(i) == combo.charAt(len)) {
                len++;
            }
            lps[i] = len;
        }
        int longest = lps[combo.length() - 1];
        String suffix = s.substring(longest);
        String prefix = reverseString(suffix);
        return prefix + s;
    }
    private String reverseString(String s) {
        char[] arr = s.toCharArray();
        int i = 0, j = arr.length - 1;
        while (i < j) {
            char tmp = arr[i];
            arr[i] = arr[j];
            arr[j] = tmp;
            i++;
            j--;
        }
        return new String(arr);
    }
}

