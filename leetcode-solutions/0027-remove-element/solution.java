class Solution {
    public int removeElement(int[] nums, int val) {
        for(int i=0;i<nums.length;i++){
            if(nums[i]==val){
                nums[i]=101;
            }
        }
        Arrays.sort(nums);
        int j=0;
       for(j=0;j<nums.length;j++){
        if(nums[j]==101){
            break;
        }
       }
        return j;
    }
}
