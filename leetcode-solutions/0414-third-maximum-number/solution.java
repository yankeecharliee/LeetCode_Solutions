import java.util.*;
class Solution {
    public int thirdMax(int[] nums) {
            Arrays.sort(nums);
            int temp=nums[nums.length-1];
            int count=1;
            if(nums.length<3){
                return temp;
            }
            
        for(int i=nums.length-1;i>=0;i--){
          
            if(nums[i]<temp){
                temp=nums[i];
                count++;
            }
        if(count==3){
            return temp;
        }
        }
        return nums[nums.length-1];
    }
}
