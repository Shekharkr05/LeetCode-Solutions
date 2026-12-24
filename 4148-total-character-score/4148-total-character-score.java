class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int sum=0;
        for(var i:word.toCharArray()){
           int t=chars.indexOf(i);
            if(t!=-1&&limits[t]!=0){
              sum++;
              limits[t]-=1;
            }
        }
        return sum;
    }
}