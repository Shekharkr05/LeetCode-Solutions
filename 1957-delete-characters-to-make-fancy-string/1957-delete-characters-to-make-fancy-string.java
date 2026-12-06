class Solution {
    public String makeFancyString(String s) {
        int count=1;
        char prev='1';
        StringBuilder b=new StringBuilder();
        for(var i:s.toCharArray()){
            if(prev!=i)count=1;
            else count++;
            if(count<=2)b.append(i);
            prev=i;
        }
        return b+"";
    }
}