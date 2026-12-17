class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        List<List<Integer>> list=new ArrayList<>();
        for(int i=0;i<n;i++)list.add(new ArrayList<>());
        for(int[]edge:edges){
            list.get(edge[0]).add(edge[1]);
            list.get(edge[1]).add(edge[0]);
        }
        boolean visited[]=new boolean[n];
        return dfs(visited,list,source,destination);
    }
    boolean dfs(boolean []visited,List<List<Integer>>list,int current,int destiny){
     if(current==destiny)return true;
     visited[current]=true;
     for(var neb:list.get(current)){
        if(!visited[neb]){
            if(dfs(visited,list,neb,destiny))return true;
        }
     }
     return false;
    }
}