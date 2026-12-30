class Solution {
    public int[] scoreValidator(String[] events) {
        int s=0,c=0;
        for(var i:events){
            if(i.equals("W"))c++;
            else if(i.equals("WD"))s++;
            else if(i.equals("NB"))s++;
            else s+=Integer.parseInt(i);
            if(c==10)break;
        }
        
        return new int[]{s,c};
    }
}