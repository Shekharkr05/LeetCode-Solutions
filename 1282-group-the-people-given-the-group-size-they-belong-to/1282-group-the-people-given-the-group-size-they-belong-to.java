class Solution {
    public List<List<Integer>> groupThePeople(int[] groupSizes) {
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<groupSizes.length;i++){
            if(groupSizes[i]!=-1)list.add(Group(groupSizes,groupSizes[i]));
        }
        return list;
      }
        List<Integer> Group(int[] groupSizes,int n){
            ArrayList<Integer> list=new ArrayList<>();
            
         for(int i=0;i<groupSizes.length;i++){
            if(groupSizes[i]==n){
                list.add(i);
               groupSizes[i]=-1;
         }
         if(list.size()==n)break;
         }
         return list;
    }
}