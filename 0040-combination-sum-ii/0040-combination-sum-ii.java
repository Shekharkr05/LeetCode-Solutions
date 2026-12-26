class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(candidates);
        subseq(0,candidates,target,ans,new ArrayList<Integer>());
        return ans;
    }
    void subseq(int ind,int[] candidates,int target,List<List<Integer>> ans,List<Integer> list){
        if(target==0){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=ind;i<candidates.length;i++){
            if(i>ind&&candidates[i]==candidates[i-1])continue;
            if(candidates[i]>target)break;
            list.add(candidates[i]);
            subseq(i+1,candidates,target-candidates[i],ans,list);
            list.remove(list.size()-1);
            
        }
    }
}
//gives tle error;
       /* HashSet<List<Integer>> list=new HashSet<>();
        Arrays.sort(candidates);
         subseq(0,candidates,target,new ArrayList<>(),list);
        return new ArrayList<>(list);
    }
    void subseq(int index,int []candidates,int target,List<Integer> l,HashSet<List<Integer>> list){
       
          if(target==0){
            list.add(new ArrayList<Integer>(l));
           return; 
          }
          
        if(candidates[index]>target||index==candidates.length-1)return;
        l.add(candidates[index]);
        subseq(index+1,candidates,target-candidates[index],l,list);
        l.remove(l.size()-1);
        subseq(index+1,candidates,target,l,list);
    }
}*/