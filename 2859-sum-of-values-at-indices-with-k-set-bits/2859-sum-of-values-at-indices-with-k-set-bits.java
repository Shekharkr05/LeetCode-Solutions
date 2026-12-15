class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int sum=0,n=nums.size();
       for(var i=0;i<n;i++) if(countBits(Integer.toBinaryString(i))==k)sum+=nums.get(i);
       return sum;
    }
    int countBits(String x){
        int c=0;
        for(var i:x.toCharArray())if(i=='1')c++;
        return c;
    }
}