class Solution {
    public int[] sortByBits(int[] arr) {
       List<int []> list=new ArrayList<>();
       for(int i:arr)list.add(new int[]{i,Count(Integer.toBinaryString(i))});
        list.sort(Comparator.comparingInt((int[] a) -> a[1]).thenComparingInt(a -> a[0]));
       int x=0;
       for(int i[]:list)arr[x++]=i[0];
        return arr;
    }
    int Count(String x){
        int c=0;
        for(var i:x.toCharArray())if(i=='1')c++;
        return c;
    }
}