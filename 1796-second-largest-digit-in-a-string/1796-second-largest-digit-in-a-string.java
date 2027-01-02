class Solution {
    public int secondHighest(String s) {
        TreeSet<Integer> set=new TreeSet<>();
        for(var i:s.toCharArray())if(Character.isDigit(i))set.add(i-'0');
        if(set.size()<2)return -1;
        set.pollLast();
        return set.pollLast();
    }
}