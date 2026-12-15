class Solution {
    public boolean isAcronym(List<String> words, String s) {
        StringBuilder b=new StringBuilder();
        for(var i:words)b.append(i.charAt(0));
        return (s.equals(b+""));
        
    }
}