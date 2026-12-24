class Solution {
    public int findPermutationDifference(String s, String t) {
        int diff=0;
        for(var i:s.toCharArray()){
            diff+=Math.abs(s.indexOf(i)-t.indexOf(i));
        }
        return diff;
    }
}