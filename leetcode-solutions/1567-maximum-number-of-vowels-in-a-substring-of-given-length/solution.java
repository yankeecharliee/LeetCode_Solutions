class Solution {
    public int maxVowels(String s, int k) {
        int left=0;
        int right=k-1;
        int max=0;
        
        for(int i=left;i<=right;i++){
            char c=s.charAt(i);
            if(c=='a'||c=='u'||c=='o'||c=='i'||c=='e'){
                max++;
            }
        }
        
        int currmax=max;
        while(right+1<s.length()){
            right++;
            char c=s.charAt(right);
            char b=s.charAt(left);
            
            if(c=='a'||c=='u'||c=='o'||c=='i'||c=='e'){
                currmax++;
            }
             if(b=='a'||b=='u'||b=='o'||b=='i'||b=='e'){
                currmax--;
            }
            max=Math.max(max, currmax);
            left++;
           
        }
        return max;
    }
}
