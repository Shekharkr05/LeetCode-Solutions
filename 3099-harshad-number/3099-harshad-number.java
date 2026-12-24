class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
        int t=0,k=x;
        while(k>0){
        t+=k%10;
        k/=10;
        }
        return x%t==0?t:-1;
    }

}