class Solution {
    public int mySqrt(int x) {
       if(x<2){
        return x;
       }
        else{
            int low=2;
            int high=x/2;
            int ans=1;
            while(low<=high){
                int mid=(low+high)/2;
                if((long)mid*mid==x){
                    ans=mid;
                   return ans;
                }else if((long)mid*mid<x){
                    ans=mid;
                    low=mid+1;
                }else {  
                high=mid-1;}
            }
             return ans;
        }
       
    }
}
