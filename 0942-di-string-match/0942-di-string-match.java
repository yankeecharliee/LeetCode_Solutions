class Solution {
    public int[] diStringMatch(String s) {
        int[] ans=new int[s.length()+1];
        Stack<Integer> st=new Stack<>();
        int c=0;
        for(int i=0;i<=s.length();i++){
            st.push(i);
            if(i==s.length()||s.charAt(i)=='I'){
                ans[st.pop()]=c++;
            }
        }
        while(!st.isEmpty()){
            ans[st.pop()]=c++;
        }
       return ans;
    }
}