class Solution {
    public boolean checkIfPangram(String sentence) {
        boolean[] seen = new boolean[26]; // track letters a-z

        for (char c : sentence.toCharArray()) {
            seen[c - 'a'] = true; // mark letter as seen
        }

        // check if all letters are seen
        for (boolean present : seen) {
            if (!present) {
                return false;
            }
        }

        return true;
    }
}
