class Solution {
    public int[] findDegrees(int[][] matrix) {
        List<List<Integer>> list=new ArrayList<>();
        int n=matrix.length;
        for(int i=0;i<n;i++)list.add(new ArrayList<>());
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==1){
                    list.get(i).add(j);
                   
                }
            }
        }
        int arr[]=new int[n];
        int t=0;
          for(int i=0;i<n;i++)arr[t++]=list.get(i).size();
        
        return arr;
    }
}