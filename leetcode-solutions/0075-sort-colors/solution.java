class Solution {
    public void sortColors(int[] nums) {
        int arr[]={0,0,0};
        
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                arr[0]++;
            }
            else if(nums[i]==1){
                arr[1]++;
            }
            else{
                arr[2]++;
            }
        }
        int i=0;
        while(i<nums.length){
            if(i<arr[0]){
            nums[i]=0;}
            else if(i<arr[0]+arr[1]&&i>=arr[0]){
                nums[i]=1;
            }
            else{
                nums[i]=2;
            }
            i++;

        }
        
    }
}
