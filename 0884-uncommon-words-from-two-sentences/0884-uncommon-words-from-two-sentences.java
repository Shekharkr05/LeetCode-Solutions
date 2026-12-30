class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        HashMap<String,Integer> map=new HashMap<>();
        String a[]=s1.split(" ");
        String b[]=s2.split(" ");
        for(var i:a)map.put(i,map.getOrDefault(i,0)+1);
        for(var i:b)map.put(i,map.getOrDefault(i,0)+1);
        Set<String> set=new HashSet<>();
        for(var i:map.keySet())if(map.get(i)==1)set.add(i);
        return set.toArray(new String[0]);
    }
}