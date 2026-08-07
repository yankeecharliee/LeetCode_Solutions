class Solution {
    public int myAtoi(String s) {
        int num=0;
        int sign=1;
        int i=0;
       String s1=s.trim();
       if (s1.length() == 0) return 0;

       if(s1.charAt(0)=='-'){
        sign=-1;
         i=1;
       }
       if(s1.charAt(0)=='+'){
        sign=1;
         i=1;
       }
       while(i<s1.length()){
        int digit=(s1.charAt(i)-'0');
            if (Character.isDigit(s1.charAt(i))){

                if (num > (Integer.MAX_VALUE - digit) / 10) {
                return (sign == 1) ? Integer.MAX_VALUE : Integer.MIN_VALUE;
            }
            num=num*10+digit;
            }else{
                break;
            }
            i++;}
            
             return num*sign; 
    }
}
