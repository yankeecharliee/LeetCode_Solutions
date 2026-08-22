class Solution {
    public int[] runningSum(int[] nums) {
        int arr[]=sum(nums);
        return arr;
    }
    public static int[] sum(int[] arr){
        int sum[]=new int[arr.length];
        sum[0]=arr[0];
        for(int i=1;i<arr.length;i++){
            sum[i]=sum[i-1]+arr[i];
        }
        return sum;
    }
}
