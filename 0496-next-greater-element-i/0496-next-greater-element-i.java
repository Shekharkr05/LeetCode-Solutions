class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n=nums1.length,x=0;
        int arr[]=new int[n];
        for(var i:nums1){
            arr[x++]=element(nums2,i);
        }
        return arr;
    }
    int element(int[] nums,int i){
        int t=-1;
        boolean k=false;
        for(var x:nums){
            if(x==i)k=true;
            if(k&&x>i){
                t=x;
                break;
            }
            
        }
        return t;
    }
}