class Solution {
    public int totalMoney(int n) {
        int day=1;
        int weekstart=1;
        int amount=0;
       while(day<=n){
        int weeklyamount=0;
        int deposit=weekstart;
        for(int i=0;i<7&&day<=n;i++){
            weeklyamount+=deposit;
            deposit++;
            day++;
        }
        weekstart++;
        amount=amount+weeklyamount;
       }
       return amount;
    }
}
