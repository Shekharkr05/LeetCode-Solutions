class Solution {
    int max=-1;
    public int countMaxOrSubsets(int[] nums) {
        ArrayList<ArrayList<Integer>> list2=new ArrayList<>();
         subsets(0,nums,new ArrayList<Integer>(),list2);
         int c=0;
         for(ArrayList<Integer> i:list2)if(or(i)==max)c++;
         return c;
    }
    void subsets(int indx,int[] nums,ArrayList<Integer> list,ArrayList<ArrayList<Integer>> list2){
    if(indx==nums.length){
        list2.add(new ArrayList<>(list));
        max=Math.max(max,or(list));
        return;
    }
    list.add(nums[indx]);
    subsets(indx+1,nums,list,list2);
    list.remove(list.size()-1);
    subsets(indx+1,nums,list,list2);
    }
    int or(ArrayList<Integer> list){
        int or=0;
        for(int i=0;i<list.size();i++)or=list.get(i)|or;
        return or;
    }
}