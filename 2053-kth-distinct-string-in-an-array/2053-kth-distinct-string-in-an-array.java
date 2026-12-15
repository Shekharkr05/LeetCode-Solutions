class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map=new HashMap<>();
        for(var i:arr)map.put(i,map.getOrDefault(i,0)+1);
        int c=0;
        for(var i:arr){
         if(map.get(i)==1){
            c++;
            if(c==k)return i;
         }
        }
        return "";
    }
}