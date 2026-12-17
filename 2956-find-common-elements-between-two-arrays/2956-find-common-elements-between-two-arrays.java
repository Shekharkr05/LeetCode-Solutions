class Solution {
    public int[] findIntersectionValues(int[] nums1, int[] nums2) {
        int c=0,d=0;
        for(int i:nums1)if(answerFinder(i,nums2)==true)c++;
         for(int i:nums2)if(answerFinder(i,nums1)==true)d++;
         return new int[] {c,d};
    }
    boolean answerFinder(int x,int arr[]){
       for(int i:arr)if(i==x)return true;
       return false;
    }
}