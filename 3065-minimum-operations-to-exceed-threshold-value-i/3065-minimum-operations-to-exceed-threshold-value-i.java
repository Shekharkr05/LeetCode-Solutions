class Solution {
    public int minOperations(int[] nums, int k) {
        Arrays.sort(nums);
        var c=0;
        for(int i:nums)if(i<k)c++;
        return c;
    }
}