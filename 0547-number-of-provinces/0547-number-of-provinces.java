class Solution {
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> list=new ArrayList<>();
        int x=isConnected.length;
        for(int i=0;i<=x;i++)list.add(new ArrayList<Integer>());
        for(int i=0;i<x;i++){
            for(int j=0;j<x;j++){
                if(isConnected[i][j]==1){
                    list.get(i).add(j);
                    list.get(j).add(i);
                }
            }
        }
        int v[]=new int[x];
        int c=0;
        for(int i=0;i<x;i++){
            if(v[i]==0){
                c++;
                dfs(i,v,list);
        }
        }
        return c;
    }
    void dfs(int c,int[] visited,List<List<Integer>> list){
        visited[c]=1;
        for(int neb:list.get(c)){
            if(visited[neb]==0)dfs(neb,visited,list);
        }
    }
}