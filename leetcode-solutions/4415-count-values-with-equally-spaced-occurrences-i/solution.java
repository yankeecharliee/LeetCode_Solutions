class Solution {
    public int countSpecialIntegers(int[] nums) {
        int count=0;
        for(int i=0;i<nums.length;i++){
            int first=-1;
            int second=-1;
            int third=-1;
            for(int j=0;j<nums.length;j++){
                if(nums[i]==nums[j]&&nums[i]!=0){
                    if(first==-1){
                        first=j;
                    }else if(second==-1){
                        second=j;
                        nums[j]=0;
                    }else if(third==-1){
                        third=j;
                        nums[j]=0;
                    }else{
                        nums[j]=0;
                        third=-3;
                    }
                }
            
            }
            nums[i]=0;
            if(third>=0&&third-second==second-first){
                count++;
            }
        }
        return count;
    }
}
