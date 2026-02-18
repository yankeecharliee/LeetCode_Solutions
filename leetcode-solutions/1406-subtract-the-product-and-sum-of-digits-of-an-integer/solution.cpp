class Solution {
public:
    int subtractProductAndSum(int n) {
        int pro=1;
        int sum=0;
        while(n!=0){
            int r=n%10;
            n=n/10;
            pro=pro*r;
            sum=sum+r;
        }
        int diff=pro-sum;
        return diff ;
    }
};
