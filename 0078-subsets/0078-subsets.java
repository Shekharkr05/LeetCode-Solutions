class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        
        List<List<Integer>> ans=new ArrayList<>();
        if(nums.length==0)return ans;
         all(nums,ans,0,new ArrayList<Integer>());
         return ans;
    }
    void all(int []nums, List<List<Integer>> ans,int index,List<Integer> list){
        if(nums.length==index){
            ans.add(new ArrayList<Integer>(list));
            return;
        }
        list.add(nums[index]);
        all(nums,ans,index+1,list);
        list.remove(list.size()-1);
        all(nums,ans,index+1,list);
        

    }
}