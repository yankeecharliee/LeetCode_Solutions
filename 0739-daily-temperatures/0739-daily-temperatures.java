class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> st=new Stack<>();
        int[] ans=new int[temperatures.length];
        int i=0;
        for(i=0;i<ans.length;i++){
            while(!st.isEmpty()&&temperatures[i]>temperatures[st.peek()]){
                int prev=st.pop();
                ans[prev]=i-prev;
            }
            st.push(i);
            
        }
        while(!st.isEmpty()&&i<ans.length){
            ans[i++]=0;
        }
        return ans;
    }
}