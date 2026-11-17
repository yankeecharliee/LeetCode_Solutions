class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
       int i=0;
       int j=0;
       int k=0;
       int[] ans=new int[nums1.length];
       while(i<nums1.length-nums2.length&&j<nums2.length){
            if(nums1[i]<nums2[j]){
                ans[k++]=nums1[i++];
            }else{
                ans[k++]=nums2[j++];
            }
       }
       while(i<nums1.length-nums2.length){
        ans[k++]=nums1[i++];
       }
       while(j<nums2.length){
        ans[k++]=nums2[j++];
       }
       for(int l=0;l<nums1.length;l++){
        nums1[l]=ans[l];
       }
    }
}
