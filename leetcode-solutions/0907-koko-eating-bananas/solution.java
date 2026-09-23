class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        
        int low=1;
        int high=0;
        for(int pile:piles){
            high=Math.max(high,pile);
        }
       int result=high;
        while(low<=high){
            long hours=0;
             int mid=(low+high)/2;

            for(int i=0;i<piles.length;i++){
                if(piles[i]%mid==0){
                    hours+=(piles[i]/mid);
                }else {
                    hours+=(piles[i]/mid)+1;
                }
            }

            if(hours<=h){
                result=mid;
                high=mid-1;
            }else if(hours>h){
                low=mid+1;
            }
        }
        return result;
    }}

