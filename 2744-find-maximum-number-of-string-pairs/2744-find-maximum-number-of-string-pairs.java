class Solution {
    public int maximumNumberOfStringPairs(String[] words) {
        ArrayList<String> list=new ArrayList<>();
        for(var i:words)list.add(i);
        StringBuilder b=new StringBuilder();
        int count=0;
        for(int i=0;i<words.length;i++){
            b.append(words[i]).reverse();
            if(list.contains(b+"")&&words[i].charAt(0)!=words[i].charAt(1)){
                count++;
                list.remove(b+"");
                list.remove(words[i]);
            }
            b.setLength(0);
        }
        return count;
    }
}