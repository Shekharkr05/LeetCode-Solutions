class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int n=words.length,count=0;
        for(String x:words){
        boolean allow=true;
        for(int i=0;i<x.length();i++)if(allowed.indexOf(x.charAt(i))==-1)allow=false;
        if(allow)count++;
       }
        return count;
    }
}