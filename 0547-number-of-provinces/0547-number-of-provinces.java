class Solution {
    public int findCircleNum(int[][] isConnected) {
        List<List<Integer>> list=new ArrayList<>();
        int x=isConnected.length;
        for(int i=0;i<=x;i++)list.add(new ArrayList<Integer>());
        for(int i=0;i<x;i++){
            for(int j=0;j<x;j++){
                if(isConnected[i][j]==1&&i!=j){
                    list.get(i).add(j);
                    list.get(j).add(i);
                }
            }
        }
            int vis[]=new int[x];
            int c=0;
            for(int i=0;i<x;i++){
                if(vis[i]==0){
                    c++;
                    dfs(i,list,vis);
            }
            }
            return c;
    }
    void dfs(int visit,List<List<Integer>> list,int vis[]){
        vis[visit]=1;
        for(int i:list.get(visit)){
            if(vis[i]==0)dfs(i,list,vis);
        }
    }
        
    
}