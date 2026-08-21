class Solution {
    public int[] leftRightDifference(int[] nums) {
        int arr1[]=suml(nums);
        int arr2[]=sumr(nums);
        int ans[]=new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i]=Math.abs(arr1[i]-arr2[i]);
        }
        return ans;
    }
    public static int[] suml(int[] arr){
        int sum[]=new int[arr.length];
        sum[0]=0;
        for(int i=1;i<arr.length;i++){
            sum[i]=sum[i-1]+arr[i-1];
        }
        return sum;
    }

    public static int[] sumr(int[] arr){
        int sum[]=new int[arr.length];
        sum[arr.length-1]=0;
        for(int i=arr.length-2;i>=0;i--){
            sum[i]=sum[i+1]+arr[i+1];
        }
        return sum;
    }
}
