class Solution {
    public long findPermutationDifference(String s, String t) {
       HashMap<Character,Queue<Integer>> map=new HashMap<>();
       int n=t.length();
       long diff=0;
       for(int i=0;i<n;i++)map.computeIfAbsent(t.charAt(i),k->new ArrayDeque<>()).offer(i);
       for(int i=0;i<n;i++){
         diff+=Math.abs(i-map.get(s.charAt(i)).poll());
       }

       return diff;
    }
    
}