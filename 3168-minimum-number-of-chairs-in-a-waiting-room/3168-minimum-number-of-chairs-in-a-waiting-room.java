class Solution {
    public int minimumChairs(String s) {
        int max=0,sum=0;
        for(var i:s.toCharArray()){
            if(i=='E')sum++;
            else sum--;
            max=Math.max(sum,max);
        }
        return max;
    }
}