class Solution {
    public int[] decompressRLElist(int[] nums) {
        int freq=0,l=0;
        for(int i=0;i<nums.length;i+=2)freq+=nums[i];
         int arr[]=new int[freq];
        for(int i=0;i<nums.length;i+=2){
            int f=nums[i];
            int t=nums[i+1];
            for(int j=1;j<=f;j++)arr[l++]=t;
        }
        return arr;
    }
}