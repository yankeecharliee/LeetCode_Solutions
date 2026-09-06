class Solution {
    public int countGoodRotations(int[] nums) {
        long sum=0;
        for(int n:nums)
            sum+=n;
        int count=0;
        long sumpre=0;
        
        for(int i=0;i<nums.length/2;i++){
            sumpre+=nums[i];
        }
        
       for(int i=0;i<nums.length;i++){
        long remainingsum=sum-sumpre;
        if(sumpre>remainingsum){
            count++;
        }
        sumpre-=nums[i];
        sumpre+=nums[((i+(nums.length/2))%nums.length)];
            
        }
       return count; 
    }
}
