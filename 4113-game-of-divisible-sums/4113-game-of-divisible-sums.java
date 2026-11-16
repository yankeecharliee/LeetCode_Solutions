class Solution {
    public long maxDifference(int[] nums) {
        int n=nums.length;
        long next1=0;
        long next2=0;
        for(int i=n-1;i>=0;i--){
            long sum1=nums[i];
            long take1;
            if(sum1%3==0){
                take1=sum1-next1;
            }else{
                take1=sum1+next1;
            }
            long take2=Long.MIN_VALUE;
            if(i+1<n){
                long sum2=(long)nums[i]+nums[i+1];
                if(sum2%3==0){
                    take2=sum2-next2;
                }else{
                    take2=sum2+next2;
                }
            }
            long curr=Math.max(take1,take2);
            next2=next1;
            next1=curr;
        }
        return next1;
    }
}