class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        String s="";
       int j=0;
        while(true){
            if(j>=strs[0].length()){
                break;
            }
             char prev=strs[0].charAt(j);
            for(int i=1;i<strs.length;i++){
            if(j>=strs[i].length()||prev!=strs[i].charAt(j)){
                return s;
            }}
            s=s+prev;
            j++;
        }
       return s;
    }
}
