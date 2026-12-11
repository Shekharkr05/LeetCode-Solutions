class Solution {
    public int countCharacters(String[] words, String chars) {
        int count=0;
        for(var i:words)if(contains(i,chars))count+=i.length();
        return count;
    }
    boolean contains(String word,String chars){
        StringBuilder b=new StringBuilder(chars);
        for(int i=0;i<word.length();i++){
            int x=b.indexOf(word.charAt(i)+"");
            if(x==-1)return false;
            else b.deleteCharAt(x);
    }
    return true;
    }
}