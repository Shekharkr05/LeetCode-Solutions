class Solution {
    public String thousandSeparator(int n) {
        StringBuilder b=new StringBuilder(n+"");
        for(int i=b.length()-3;i>0;i-=3){
           b.insert(i,'.');
        }
       
        return b+"";
    }
}