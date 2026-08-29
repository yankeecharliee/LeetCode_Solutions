class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=First(nums,target);
        int last=Last(nums,target);
        return new int[]{first,last};

    }
    public int First(int arr[],int target){
        int low=0;
        int high=arr.length-1;
        int result=-1;
        while(low<=high){
             int mid=(low+high)/2;
            if(arr[mid]==target){
                result=mid;
                high=mid-1;
            }else if(arr[mid]<target){
                low=mid+1;
            }else high=mid-1;
        }
        return result;
    }

    public int Last(int arr[],int target){
        int low=0;
        int high=arr.length-1;
        int result=-1;
        while(low<=high){
             int mid=(low+high)/2;
            if(arr[mid]==target){
                result=mid;
                low=mid+1;
            }else if(arr[mid]<target){
                low=mid+1;
            }else high=mid-1;
        }
        return result;
    }
}
