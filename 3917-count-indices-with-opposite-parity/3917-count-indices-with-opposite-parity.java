class Solution {
    public int[] countOppositeParity(int[] nums) {
        int n=nums.length;
        int x[][]=new int[n][2];
        int odd=0,even=0;
        for(int i=0;i<n;i++){
         if(nums[i]%2==0)even++;
         else odd++;
         x[i][0]=even;
         x[i][1]=odd;
        }
       int arr[]=new int[n];
       for(int i=0;i<n;i++){
        if(nums[i]%2==0)arr[i]=x[n-1][1]-x[i][1];
        else arr[i]=x[n-1][0]-x[i][0];
       }
       return arr;
        
       
    }
}