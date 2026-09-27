class Solution {
    public int longestSubarray(int[] nums, int k) {
       
        int max=0;
        for(int i=0;i<nums.length;i++){
            int sum=0;
            HashSet<Integer> set=new HashSet<>();
            for(int j=i;j<nums.length;j++){
                sum+=nums[j];
                 int rem=((sum%k)+k)%k;
                if(rem==0){
                    max=Math.max(max,j-i+1);
                }
               int neg=((2*nums[j])%k+k)%k;
                set.add(neg);
               
                if(set.contains(rem)){
                    max=Math.max(max,j-i+1);
                }
            }
        }
        return max;
    }
}
