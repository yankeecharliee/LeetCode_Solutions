class Solution {
    public double findMaxAverage(int[] nums, int k){
        double win=0;
        for(int i=0;i<k;i++){
            win+=nums[i];
        }
        double maxavg=win/k;
        for(int i=k;i<nums.length;i++){
            win+=nums[i];
            win-=nums[i-k];
            if(win/k>maxavg){
                maxavg=win/k;
            }
        }
        return maxavg;
    }
}
