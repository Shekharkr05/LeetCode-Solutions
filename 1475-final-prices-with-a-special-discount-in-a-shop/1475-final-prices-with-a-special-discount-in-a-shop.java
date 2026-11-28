class Solution {
    public int[] finalPrices(int[] prices) {
        int n=prices.length;
        for(int i=0;i<n;i++){
            int discount=0;
            if(i!=n-1){
            discount=getDis(prices,i,prices[i]);
            }
            prices[i]-=discount;
        }
        return prices;
    }
    int getDis(int arr[],int x,int val){
        int t=0;
        for(int i=x+1;i<arr.length;i++)if(val>=arr[i])return arr[i];
        return t;
    }
}