class Solution {
    public String resultingString(String s) {
        StringBuilder b = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            if (b.length() > 0) {
                char prev = b.charAt(b.length() - 1);
                int diff = Math.abs(prev - c);
                
                // Check for adjacent letters (diff == 1) or 'a' and 'z' wrap-around (diff == 25)
                if (diff == 1 || diff == 25) {
                    b.deleteCharAt(b.length() - 1);
                    continue;
                }
            }
            b.append(c);
        }
        
        return b.toString();
    }
}
