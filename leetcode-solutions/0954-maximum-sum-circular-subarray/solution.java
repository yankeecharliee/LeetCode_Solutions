class Solution {
    public int maxSubarraySumCircular(int[] nums) {
       
        int n=nums.length;
        int minCur=0;
        int maxCur=0;
        int minSum=nums[0];
        int maxSum=nums[0];
        int totalSum=0;
       
       for(int i=0;i<nums.length;i++){
        maxCur=Math.max(nums[i],maxCur+nums[i]);
        maxSum=Math.max(maxSum,maxCur);

        minCur=Math.min(nums[i],minCur+nums[i]);
        minSum=Math.min(minSum,minCur);
        
        totalSum+=nums[i];
       }

       if(maxSum<0){
        return maxSum;
       }

       return Math.max(maxSum, totalSum-minSum);
    }
}
