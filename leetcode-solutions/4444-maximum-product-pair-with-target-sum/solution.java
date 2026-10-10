
class Solution{
    public int[] maxProductPair(int[] nums,int target){
        int n=nums.length;
        int pair[]={-1,-1};
        long max=Long.MIN_VALUE;

        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(i!=j&&nums[i]+nums[j]==target&&nums[i]>nums[j]){
                    long pro=(long)nums[i]*nums[j];

                    if(pro>max){
                        max=pro;
                        pair[0]=i;
                        pair[1]=j;
                    }
                }
            }
        }
        return pair;
    }
}

