class Solution {
    public int findCenter(int[][] edges) {
     List<List<Integer>> list=new ArrayList<>();
     int n=edges.length;
     for(int i=0;i<=n+1;i++)list.add(new ArrayList<>());
     for(int i[]:edges){
        list.get(i[0]).add(i[1]);
        list.get(i[1]).add(i[0]);
     }
     for(int i=1;i<list.size();i++)if(list.get(i).size()==n)return i;
     return -1;
    }
    
}