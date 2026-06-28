class Solution {
    public boolean squareIsWhite(String coordinates) {
        boolean x=true;
        for(int i=(int)'a';i<=(int)'h';i++){
           x=!x;
            for(int j=1;j<=8;j++){

                if(coordinates.charAt(0)==(char)i && coordinates.charAt(1)-'0'==j){
                       return x; 
                    }
                
                x=!x;
            }
           
        }
        return x;
    }
}
