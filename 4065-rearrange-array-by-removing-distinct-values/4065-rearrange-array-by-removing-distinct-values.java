class Solution {
    public int[] rearrangeArray(int[] nums) {
        List<Integer> list2=new ArrayList<>();
        while(nums.length!=list2.size()){
        List<Integer> list=new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(!list.contains(nums[i])&&nums[i]!=Integer.MAX_VALUE){
                list.add(nums[i]);
                nums[i]=Integer.MAX_VALUE;
            }
        }
        Collections.sort(list);
        for(var k:list)list2.add(k);
       
        }
        for(int i=0;i<nums.length;i++)nums[i]=list2.get(i);
        return nums;
    }
}