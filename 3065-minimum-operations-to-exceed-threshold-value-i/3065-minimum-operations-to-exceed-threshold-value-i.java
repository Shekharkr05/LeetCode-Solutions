class Solution {
    public int minOperations(int[] nums, int k) {
        
        var c=0;
        for(int i:nums)if(i<k)c++;
        return c;
    }
}