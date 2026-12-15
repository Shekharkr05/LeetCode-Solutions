class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        HashMap<Character,String> map=new HashMap<>();
        String arr[]={".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        int x=0;
        StringBuilder b=new StringBuilder();
        HashSet<String> set=new HashSet<>();
        for(var i='a';i<='z';i++)map.put(i,arr[x++]);
        for(var i:words){
            for(char j:i.toCharArray())b.append(map.get(j));
            set.add(b+"");
            b.setLength(0);
        }
        return set.size();
    }
}