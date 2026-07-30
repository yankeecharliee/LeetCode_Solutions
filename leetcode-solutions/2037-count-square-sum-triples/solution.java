class Solution {
    public int countTriples(int n) {
        int count=0;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                for(int k=1;k<=i;k++){
                    if(j*j+k*k==i*i){
                        if(j!=k){
                            count=count+1;
                        }
                    }
                }
            }
        }
        return count;
    }

}
