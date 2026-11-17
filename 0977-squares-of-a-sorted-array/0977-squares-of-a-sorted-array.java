class Solution {
    public int[] sortedSquares(int[] nums) {
        for(int i=0;i<nums.length;i++){
            nums[i]=nums[i]*nums[i];
        }
        //Merge Sort
        int[] arr=Sort(nums,0,nums.length-1);
        return arr;
    }
    public static int[] Sort(int[] nums,int si, int ei){
        if(si==ei){
            int[] bs=new int[1];
            bs[0]=nums[si];
            return bs;
        }
        int mid=(si+ei)/2;
        int[] f=Sort(nums,si,mid);
        int[] s=Sort(nums,mid+1,ei);
        return Merge(f,s);
    }
    public static int[] Merge(int[] arr1, int[] arr2){
        int i=0;
        int j=0;
        int k=0;
        int[] ans=new int[arr1.length+arr2.length];
        while(i<arr1.length&&j<arr2.length){
            if(arr1[i]<arr2[j]){
                ans[k++]=arr1[i++];
            }else{
                ans[k++]=arr2[j++];
            }
        }
        while(i<arr1.length){
            ans[k++]=arr1[i++];

        }
        while(j<arr2.length){
            ans[k++]=arr2[j++];
        }
        return ans;
    }
}