class Solution {
    public int findCenter(int[][] edges) {
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<=edges.length+1;i++)list.add(new ArrayList<Integer>());
        for(int i[]:edges){
            list.get(i[0]).add(i[1]);
            list.get(i[1]).add(i[0]);
        }
        for(int i=1;i<list.size();i++){
            if(list.get(i).size()==edges.length)return i;
        }
        return -1;
    }
}