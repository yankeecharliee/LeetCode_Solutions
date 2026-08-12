class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int j=0;
        int i=0;
        int start=0;
        int filled=gas[0];
        int k=0;
        while(i<gas.length){
             if(filled-cost[j%gas.length]>=0){
                filled=filled-cost[j%gas.length]+gas[(j+1)%gas.length];
                j++;
                i++;
            }
            else if(filled-cost[j%gas.length]<0){
                j++;
                start=j;
                filled=gas[j%gas.length];
                i=0;
                if(start>gas.length){
                    k=-1;
                    break;
                }
            }
            
        }
        if(k==-1){
            return k;
        }
        return start;
    }
}
