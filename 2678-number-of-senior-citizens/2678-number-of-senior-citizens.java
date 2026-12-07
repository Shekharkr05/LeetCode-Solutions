class Solution {
    public int countSeniors(String[] details) {
        int count=0;
        for(var i:details){
            if(Integer.parseInt(i.substring(11,13))>60)count++;
        }
        return count;
        
    }
}