class Solution {
    public int earliestTime(int[][] tasks) {
        
        int ans1=Integer.MAX_VALUE;
        for(int i=0;i<tasks.length;i++){
           
           if(tasks[i][0]+tasks[i][1]<ans1){
            ans1=tasks[i][0]+tasks[i][1];
           }
        }
        return ans1;
    }
}
