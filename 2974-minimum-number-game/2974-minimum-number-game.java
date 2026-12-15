class Solution {
    public int[] numberGame(int[] nums) {
        int n=nums.length;
        int x=0;
        Arrays.sort(nums);
        int arr[]=new int[n];
        for(int i=0;i<n;i+=2){
            arr[x++]=nums[i+1];
            arr[x++]=nums[i];
        }
        return arr;
    }
}