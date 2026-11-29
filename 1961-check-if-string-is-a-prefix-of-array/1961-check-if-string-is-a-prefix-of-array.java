class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder b=new StringBuilder();
        for(var i:words){
            b.append(i);
            if(s.equals(b+""))return true;
        }
        return false;
        
    }
}