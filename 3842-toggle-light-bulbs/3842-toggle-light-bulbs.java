class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        HashMap<Integer,Boolean> map=new HashMap<>();
        for(int i:bulbs)map.put(i,!map.getOrDefault(i,false));
        for(var i:map.keySet())if(map.get(i)==true)list.add(i);
         Collections.sort(list); 
         return list;   
    }
}