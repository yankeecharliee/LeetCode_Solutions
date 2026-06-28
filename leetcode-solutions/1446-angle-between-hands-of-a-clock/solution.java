class Solution {
    public double angleClock(int hour, int minutes) {
        double min=minutes*6.0;
        double hr=30.0*hour+minutes*0.5;
        
        
           double diff=Math.abs(min-hr);
        double result=Math.min(diff,360-diff);
        
        return result;
    }
}
