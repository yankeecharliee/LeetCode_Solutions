class Solution {
    public int trap(int[] height) {
       int i=0;
       int j=height.length-1;
       int imax=0;
       int jmax=0;
       int water=0;
       while(i<j){
        if(height[i]>height[j]){
            if(height[j]>=jmax){
                jmax=height[j];
            }else{
                water=jmax-height[j]+water;
            }
            j--;
        }
        else {
            if(height[i]>=imax){
                imax=height[i];
            }else{
                water=imax-height[i]+water;
            }
            i++;
        }
       }
       return water;
    }
}

