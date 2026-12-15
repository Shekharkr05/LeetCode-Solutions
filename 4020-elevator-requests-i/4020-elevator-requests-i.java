class Solution {
    public int elevatorRequests(int n, int[] requests) {
        int curr=0,total=0;
        for(int i:requests){
            total+=Math.abs(i-curr);
            curr=i;
        }
        return total;
    }
}