class Solution {
    public String rearrangeString(String s, char x, char y) {
        if(s.indexOf(x)==-1)return s;
        StringBuilder b=new StringBuilder();
        for(var i:s.toCharArray()){
           if(i!=x)b.append(i);
        }
        while(b.length()<s.length())b.append(x);
        return b+"";
        
    }
}