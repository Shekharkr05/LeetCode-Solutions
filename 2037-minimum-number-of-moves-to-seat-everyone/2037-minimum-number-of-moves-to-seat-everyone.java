class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        Arrays.sort(seats);
        Arrays.sort(students);
        int n=seats.length,moves=0;
        for(int i=0;i<n;i++){
        moves+=countMoves(seats[i],students[i]);
        }
        return moves;
        
    }
    int countMoves(int x,int y){
        int count=0;
        while(x!=y){
            if(x>y){
                y++;
                count++;
            } 
            else if(x<y){
                y--;
                count++;
            }
        }
        return count;
    }
}