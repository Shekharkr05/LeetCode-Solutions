class Solution {
    public double average(int[] salary) {
        double max=Double.MIN_VALUE,min=Double.MAX_VALUE,avg=0;
        for(var i:salary){
            max=Math.max(max,i);
            min=Math.min(min,i);
            avg+=i;
        }
        return (avg-max-min)/(salary.length-2);
    }
}