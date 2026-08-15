class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int i=0;
        int timeTaken=requests[0];
        while(i<requests.length-1){
            timeTaken=Math.abs(requests[i]-requests[i+1])+timeTaken;
            i++;
        }
        return timeTaken;
    }
}
