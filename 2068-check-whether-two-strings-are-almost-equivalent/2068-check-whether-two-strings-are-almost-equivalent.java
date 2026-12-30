class Solution {
    public boolean checkAlmostEquivalent(String word1, String word2) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(var i:word1.toCharArray())map.put(i,map.getOrDefault(i,0)+1);
        for(var i:word2.toCharArray())map.put(i,map.getOrDefault(i,0)-1);
        
        for(var i:map.keySet()){
            int x=Math.abs(map.get(i));
            if(x>3)return false;
        }
        return true;
    }
}