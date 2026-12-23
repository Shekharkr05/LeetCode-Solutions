class Solution {
    public boolean isSubsequence(String s, String t) {
        int p=-1;
        for(int i=0;i<s.length();i++){
            boolean find=false;
            if(t.indexOf(s.charAt(i))==-1)return false;
            for(int j=p+1;j<t.length();j++){
                if(t.charAt(j)==s.charAt(i)){
                    p=j;
                    find=true;
                    break;
                }
            }
            if(!find)return false;
        }
        return true;
    }
}