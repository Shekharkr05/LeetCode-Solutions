class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        Arrays.sort(capacity);
        int apples=0,c=0;
        for(int i:apple)apples+=i;
        for(int i=capacity.length-1;i>=0;i--){
            apples-=capacity[i];
            c++;
            if(apples<=0)break;
        }
        return c;
    }
}