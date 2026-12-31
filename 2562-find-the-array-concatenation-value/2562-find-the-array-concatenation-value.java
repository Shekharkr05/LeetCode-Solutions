class Solution {
    public long findTheArrayConcVal(int[] nums) {
        int i=0,l=nums.length-1;
        long sum=0;
        while(i<=l){
        if(i==l){
            sum+=nums[i];
            break;
        }
        sum+=Long.parseLong(nums[i]+""+nums[l]);
        i++;
        l--;
        }
        return sum;
    }
}