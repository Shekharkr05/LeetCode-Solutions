class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        boolean arr[]=new boolean[nums.length];
        prem(nums,arr,ans,new ArrayList<Integer>());
        return ans;
    }
    void prem(int nums[],boolean arr[],List<List<Integer>> ans,List<Integer> list){
        if(list.size()==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(!arr[i]){
                arr[i]=true;
                list.add(nums[i]);
            
            prem(nums,arr,ans,list);
            list.remove(list.size()-1);
            arr[i]=false;
            }
        }
    }
}