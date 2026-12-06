class Solution {
    public int getLucky(String s, int k) {
        StringBuilder b=new StringBuilder();
        int sum=0;
        for(var i:s.toCharArray()){
         b.append((((int)i)-96)+"");
        }
        
        while(k>=1){
            sum=0;
            for(int i=0;i<b.length();i++){
              sum+=b.charAt(i)-'0';
            }
      b.setLength(0);
      b.append(sum);
      k--;
        }
        return sum;
    }
}