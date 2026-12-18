class Solution {
    public int maximalNetworkRank(int n, int[][] roads) {
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<n;i++)list.add(new ArrayList<>());
        for(int i[]:roads){
            list.get(i[0]).add(i[1]);
            list.get(i[1]).add(i[0]);
        }
        int mx=0;
        for(int i=0;i<list.size();i++){
         for(int j=0;j<list.size();j++){
            int common=list.get(i).contains(j)?1:0;
          if(i!=j)mx=Math.max(mx,list.get(i).size()+list.get(j).size()-common);
         }
        }
        return mx;
    }
}