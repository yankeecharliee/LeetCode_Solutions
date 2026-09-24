class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int low=0;
        int high=0;
        for(int weight : weights ){
            low=Math.max(low,weight);
             high+=weight;
        }

        while(low<high){
            int mid=(low+high)/2;
            int load=0;
            int needed_days=1;
            for(int i=0;i<weights.length;i++){
                
                 if(load+weights[i]>mid){
                    needed_days++;
                    load=0;
                 }
                 load+=weights[i];
            }

            if(needed_days>days){
                low=mid+1;
            }else{
                high=mid;
            }
        }
        return low;
    }
}
