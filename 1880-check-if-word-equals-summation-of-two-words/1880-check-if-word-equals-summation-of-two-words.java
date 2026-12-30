class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        StringBuilder b=new StringBuilder();
        
        return equal(firstWord)+equal(secondWord)==equal(targetWord);
    }
    long equal(String word){
        StringBuilder b=new StringBuilder();
        for(var i:word.toCharArray()){
            b.append(i-'a');
        }
        return Long.parseLong(b+"");
    }
}