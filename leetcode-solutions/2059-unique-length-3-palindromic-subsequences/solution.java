class Solution {
    public int countPalindromicSubsequence(String s) {
        int n = s.length();
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, -1);
        Arrays.fill(last, -1);
        for (int i = 0; i < n; i++) {
            int idx = s.charAt(i) - 'a';
            if (first[idx] == -1) {
                first[idx] = i;
            }
            last[idx] = i;
        }
        int count = 0;
        for (int c = 0; c < 26; c++) {
            if (first[c] != -1 && last[c] != -1 && first[c] < last[c]) {
                Set<Character> middle = new HashSet<>();
                for (int i = first[c] + 1; i < last[c]; i++) {
                    middle.add(s.charAt(i));
                }
                count += middle.size();
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Solution sol = new Solution();
        System.out.println(sol.countPalindromicSubsequence("aabc"));
        System.out.println(sol.countPalindromicSubsequence("adc"));   
        System.out.println(sol.countPalindromicSubsequence("bbcbaba")); 
    }
}

