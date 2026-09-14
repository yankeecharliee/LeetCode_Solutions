class Solution {
    public int minSteps(String s, String t) {
        int []freqs=new int[26];
        int []freqt=new int[26];
        for(int i=0;i<s.length();i++){
            freqs[s.charAt(i)-'a']++;
        }
        for(int i=0;i<s.length();i++){
            freqt[t.charAt(i)-'a']++;
        }
        int count1=0;
        for(int k=0;k<26;k++){
            if(freqs[k]-freqt[k]>=0)
                count1+=freqs[k]-freqt[k];
        }
        return count1;
    }
}
