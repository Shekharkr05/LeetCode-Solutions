class Solution {
    public int[] concatWithReverse(int[] nums) {
        int n=nums.length;
        int arr[]=new int[2*n];
        int k=1;
        for(int i=0;i<2*n;i++){
            if(i>n-1)arr[i]=nums[(2*n)-i-1];

            else arr[i]=nums[i];
        }
        return arr;
        
    }
}