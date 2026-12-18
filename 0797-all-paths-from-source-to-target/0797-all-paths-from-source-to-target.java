class Solution {
    public List<List<Integer>> allPathsSourceTarget(int[][] graph) {
        List<List<Integer>> list=new ArrayList<>();
        ArrayList<Integer> path=new ArrayList<>();
        
         /*path.add(0);
        for(int i=0;i<graph[0].length;i++)dfs(graph[0][i],graph.length-1,list,graph,path));
        if graph is empty it will give error so*/
        dfs(0,graph.length-1,list,graph,path);
        
        return list;
     }
    
    void dfs(int x,int target,List<List<Integer>> list,int[][] graph,ArrayList<Integer> path){
      path.add(x);
    if(x==target){
        list.add(new ArrayList<>(path));
        path.remove(path.size()-1);
        return;
    }

    for(int next:graph[x])dfs(next,target,list,graph,path);
    path.remove(path.size()-1);
    }
    
}