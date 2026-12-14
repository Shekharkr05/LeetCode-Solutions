class Solution {
    public int missingInteger(int[] nums) {
        HashSet<Integer> set=new HashSet<Integer>();
        for(int i:nums)set.add(i);
        int counter=nums[0];
        for(int i=1;i<nums.length;i++){
          if(nums[i]==nums[i-1]+1)counter+=nums[i];
          else break;
        }
        while(set.contains(counter))counter++;
        return counter;
    }
}