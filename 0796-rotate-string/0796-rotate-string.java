class Solution {
    public boolean rotateString(String s, String goal) {
        int n=s.length();
        if(s.length()!=goal.length())return false;
        if(s.length()==0)return true;
        StringBuilder b=new StringBuilder(s);
        if((b+"").equals(goal))return true;
       for(int i=0;i<n-1;i++){
       char temp=s.charAt(i);
       b.deleteCharAt(0);
       b.append(temp);
       if((b+"").equals(goal))return true;
       }
       return false;
    }
}