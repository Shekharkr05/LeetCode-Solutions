class Solution {
    public int findJudge(int n, int[][] trust) {
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<=n;i++)list.add(new ArrayList<Integer>());
        for(int i[]:trust)list.get(i[0]).add(i[1]);
       for(int i=1;i<=n;i++){
        if(list.get(i).size()==0&&trust(i,list))return i;
       }

    return -1;
        
        
    }
    boolean trust(int x,List<List<Integer>> list){
        for(int i=1;i<list.size();i++)if(!list.get(i).contains(x)&&i!=x)return false;
        return true;
    }
}