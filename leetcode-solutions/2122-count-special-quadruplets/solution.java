class Solution {
    public int countQuadruplets(int[] nums) {
        int count=0;
        for(int i=3;i<nums.length;i++){
            for(int j=2;j<i;j++){
                for(int k=1;k<j;k++){
                    for(int l=0;l<k;l++){
                        if(nums[l]+nums[k]+nums[j]==nums[i]){
                            count++;
                        }
                    }
                }
            }
        }
        return count;
    }
}
