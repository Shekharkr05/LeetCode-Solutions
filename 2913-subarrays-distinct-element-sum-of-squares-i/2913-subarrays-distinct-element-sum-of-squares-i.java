class Solution {
    public int sumCounts(List<Integer> nums) {
        int c=0;
        for(int i=0;i<nums.size();i++){
            HashSet<Integer> set=new HashSet<>();
            for(int j=i;j<nums.size();j++){
                set.add(nums.get(j));
               int k=set.size();
               c+=k*k;
            }
        }
        return c;
    }
    

}