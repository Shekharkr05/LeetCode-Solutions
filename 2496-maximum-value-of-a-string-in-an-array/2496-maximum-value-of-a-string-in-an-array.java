class Solution {
    public int maximumValue(String[] strs) {
        int max=0;
        for(var l:strs){
            int sum=-1;
           for(int i=0;i<l.length();i++){
            if(Character.isLetter(l.charAt(i)))sum=l.length();

           }
           if(sum==-1)sum=Integer.parseInt(l);
           max=Math.max(sum,max);
        }
        return max;
    }
}