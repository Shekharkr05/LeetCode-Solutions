class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
      List<List<Integer>> ans=new ArrayList<>();
      Arrays.sort(nums);
      sub(0,nums,ans,new ArrayList<Integer>());
      return ans;  
    }
    void sub(int index,int[] nums,List<List<Integer>> ans,List<Integer> list){
        
            ans.add(new ArrayList<Integer>(list));
           
        
        for(int i=index;i<nums.length;i++){
            if(i!=index&&nums[i]==nums[i-1])continue;
            list.add(nums[i]);
            sub(i+1,nums,ans,list);
            list.remove(list.size()-1);
        }
    }
}