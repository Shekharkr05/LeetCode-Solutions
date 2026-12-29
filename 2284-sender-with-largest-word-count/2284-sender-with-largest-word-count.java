class Solution {
    public String largestWordCount(String[] messages, String[] senders) {
        HashMap<String,Integer> map=new HashMap<>();
        int t=0;
        for(String x:senders){
            
            String i[]=messages[t++].split(" ");
           
            map.put(x,map.getOrDefault(x,0)+i.length);
        }
        int max=0;
        StringBuilder b=new StringBuilder();
        for(var i:map.keySet()){
            int k=map.get(i);
         if(max<k){
            max=k;
            b.setLength(0);
            b.append(i);
         }
         else if(max==k){
           if(i.compareTo(b+"")>0){
            b.setLength(0);
            b.append(i);
           }
         }
        }
        return b+"";
    }
}