class Solution {
    public void reverseString(char[] s) {
        char []str=new char[s.length];
        for(int i=0;i<s.length;i++){
            str[i]=s[s.length-1-i];
        }
        for(int i=0;i<s.length;i++){
            s[i]=str[i];
        }
    }
}
