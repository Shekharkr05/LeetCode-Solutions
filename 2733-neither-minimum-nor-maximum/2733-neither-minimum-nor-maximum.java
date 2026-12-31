class Solution {
    public int findNonMinOrMax(int[] nums) {
        int max=Integer.MIN_VALUE,min=Integer.MAX_VALUE;
        for(int i:nums){
            max=Math.max(max,i);
            min=Math.min(min,i);
        }
        for(int i:nums)if(i!=max&&i!=min)return i;
        return -1;
    }
}