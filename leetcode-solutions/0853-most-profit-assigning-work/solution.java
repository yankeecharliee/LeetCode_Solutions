class Solution {
    public int maxProfitAssignment(int[] difficulty, int[] profit, int[] worker) {
        int totalProfit = 0;
        for (int i = 0; i < worker.length; i++) {
            int maxProfitForWorker = 0; 
            for (int j = 0; j < difficulty.length; j++) {
                if (difficulty[j] <= worker[i]) {
                   
                    maxProfitForWorker = Math.max(maxProfitForWorker, profit[j]);
                }
            }
            
            totalProfit += maxProfitForWorker;
        }
        
        return totalProfit;
    }
}

