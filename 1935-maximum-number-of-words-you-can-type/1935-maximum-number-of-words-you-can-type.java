class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        String arr[]=text.split(" ");
        int c=0;
        for(var i:arr){
            boolean valid=true;
            for(var j:brokenLetters.toCharArray()){
                if(i.indexOf(j)!=-1){
                    valid=false;
                    break;
                }
            }
            if(valid)c++;
        }
        return c;
    }
}