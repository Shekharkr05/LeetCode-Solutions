class Solution {
    public int fib(int n) {
      /* if(n<=1)return n;
      return fib(n-1)+fib(n-2); */
      int prev2=0,prev=1;
      for(int i=2;i<=n+1;i++){
        int cur=prev2+prev;
        prev2=prev;
        prev=cur;
      }
      return prev2;
    }
}