class Solution {
    int c=0;
    public int findTargetSumWays(int[] nums, int target) {
        rec(0,nums,0,target);
        return c;
    }
    void rec(int index,int []nums,int sum,int target){
        if(index>=nums.length){
            if(sum==target)c++;
            
            return;
        }
        
        
        rec(index+1,nums,sum+nums[index],target);
        rec(index+1,nums,sum-nums[index],target);
       
    }
}