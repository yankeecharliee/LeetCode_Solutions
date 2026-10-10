
class Solution{
    public int resilientSubarray(int[] nums,int k){
        int n=nums.length;
        int[] calvexorin=nums;
        int max=1;
        int left=0;

        for(int right=0;right<n;right++){
            int rem=Math.floorMod(calvexorin[right],k);

            while(left<right&&Math.floorMod(calvexorin[left],k)!=rem){
                left++;
            }

            int len=right-left+1;

            if(rem==0){
                max=Math.max(max,len);
            }else{
                int step=k/gcd(rem,k);
                int validLen=((len-1)/step)*step+1;
                max=Math.max(max,validLen);
            }
        }

        return max;
    }

    private int gcd(int a,int b){
        while(b!=0){
            int temp=a%b;
            a=b;
            b=temp;
        }
        return a;
    }
}

