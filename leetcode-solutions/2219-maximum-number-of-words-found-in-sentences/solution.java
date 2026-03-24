class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxWords = 0;

        for (String sentence : sentences) {
            // Split by space to get words
            String[] words = sentence.split(" ");
            // Update maximum
            maxWords = Math.max(maxWords, words.length);
        }

        return maxWords;
    }
}
