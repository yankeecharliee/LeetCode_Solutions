class Solution {
    public int nearestDrone(int[][] drones, int[] target) {
        int smallestDist=101;
        int k=0;
        for(int i=0;i<drones.length;i++){
           
            int dist=Math.abs(drones[i][0]-target[0])+Math.abs(drones[i][1]-target[1]);
            
            if(dist<=drones[i][2]){
                if(smallestDist>dist){
                    smallestDist=dist;
                    k=i;
                }
            }
        }if(smallestDist==101){
            return -1;
        }else
        return k;
        
    }
}
