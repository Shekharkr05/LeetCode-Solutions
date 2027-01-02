class Solution {
    public int longestSubarray(int[] nums) {
        int max=2,n=nums.length,c=2;
        if(n<=2)return n;
       for(int i=0;i<n-2;i++){
        if(nums[i+2]==nums[i+1]+nums[i])c++;
        else c=2;
            max=Math.max(max,c);
        }
        return max;
    }
}