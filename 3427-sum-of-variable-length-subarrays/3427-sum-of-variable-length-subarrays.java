class Solution {
    public int subarraySum(int[] nums) {
        int n=nums.length,sum=0;
        for(int i=0;i<n;i++){
        sum+=count(Math.max(0,i-nums[i]),i,nums);
        }
        return sum;
    }
    int count(int s,int e,int []arr){
        int sum=0;
        for(int i=s;i<=e;i++)sum+=arr[i];
        return sum;
    }
}