class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        List<Integer> ll=new ArrayList<>();
        find(low, high,ll,1);
        return ll;
       
    }    
    public static void find(int low, int high, List<Integer> ll,int ans){
        if(ans>=low&&ans<=high){
            ll.add(ans);
        }
        if(ans>high){
            return;
        }


        if(ans%10!=9){
            find(low , high, ll, ans+no(ans));
        }else{
            find(low,high,ll,no1(ans));
        }
    }
    public static int no(int ans){
        int count=0;
        while(ans>0){
            ans=ans/10;
            count++;
        }
        int sum=0;
        for(int i=1;i<=count;i++){
            sum=sum*10+1;
        }
        return sum;
    }
    public static int no1(int ans){
        int count=0;
        int n=ans;
        while(n>0){
            n=n/10;
            count++;
        }
        int x=0;
        for(int i=1;i<=count+1;i++){
            x=x*10+i;
        }
        return x;
    }
}