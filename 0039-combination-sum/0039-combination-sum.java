class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> list2=new ArrayList<>();
        subseq(candidates,0,target,list2,new ArrayList<>());
        return list2;
    }
    void subseq(int[] candidates,int index,int target,List<List<Integer>> list2,List<Integer> list){
        if(target<0)return;
        if(index==candidates.length){
          if(target==0)list2.add(new ArrayList<Integer>(list));
          return;
        }
        list.add(candidates[index]);
        target-=candidates[index];
        subseq(candidates,index,target,list2,list);
        target+=candidates[index];
        list.remove(list.size()-1);
        subseq(candidates,index+1,target,list2,list);
    }
}