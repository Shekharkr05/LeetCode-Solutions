class Solution {
    public int[] applyOperations(int[] nums) {
        int j=0,count=0;
        for(int i=0;i<nums.length-1;i++){
        if(nums[i]==nums[i+1]){
            nums[i]=nums[i]*2;
            nums[i+1]=0;
        
        }
        }
        return zeroShifter(nums);
    }
    int[] zeroShifter(int[] x){
        int t=x.length,k=0;
        int arr[]=new int[t];
        for(int i=0;i<t;i++)if(x[i]!=0)arr[k++]=x[i];
        for(int i=k;i<t;i++)arr[i]=0;
        return arr;

    }
}