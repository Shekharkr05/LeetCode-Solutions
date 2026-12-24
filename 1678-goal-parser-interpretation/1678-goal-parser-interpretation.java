class Solution {
    public String interpret(String command) {
        String x=command.replace("(al)","al");
        String t=x.replace("()","o");
        
        return t;
    }
}