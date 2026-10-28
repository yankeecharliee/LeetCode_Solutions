class Solution {
    public List<List<String>> partition(String s) {
         List<String> ll=new ArrayList<>();
         List<List<String>> ans=new ArrayList<>();
        Partition(s,ll,ans);
        return ans;
    }
    public static void Partition(String ques, List<String> ll,List<List<String>> ans){
        if(ques.length()==0){
           ans.add(new ArrayList<>(ll));
            return;
        }

        for(int cut=1; cut<=ques.length();cut++){
            String s=ques.substring(0,cut);
            if(Is_Palindrome(s)){
                ll.add(s);
            Partition(ques.substring(cut),ll,ans);
            ll.remove(ll.size()-1);
            }
        }
    }
    public static boolean Is_Palindrome(String s){
        int left=0;
        int right=s.length()-1;
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}