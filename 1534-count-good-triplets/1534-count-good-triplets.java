class Solution {
    public int countGoodTriplets(int[] arr, int a, int b, int c) {
        int x=arr.length,count=0;
        for(int i=0;i<x;i++){
        for(int j=i+1;j<x;j++){
        for(int k=j+1;k<x;k++){
        if(Math.abs(arr[i]-arr[j])<=a&&Math.abs(arr[j]-arr[k])<=b&&Math.abs(arr[i]-arr[k])<=c)count++;
        }
        }
        }
        return count;
    }
}