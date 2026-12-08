class Solution {
    public boolean strongPasswordCheckerII(String password) {
        char prev='?';
        boolean u=false,l=false,digit=false,sp=false,previous=false;
        String special="!@#$%^&*()-+";
        for(var i:password.toCharArray()){
            if(i==prev)previous=true;
            if(Character.isDigit(i))digit=true;
            else if(special.indexOf(i)!=-1)sp=true;
            else{
            if(Character.isUpperCase(i))u=true;
            else if(Character.isLowerCase(i))l=true;
            }
            prev=i;
        }
        return (password.length()>=8&&u&&l&&digit&&sp&&previous==false);
        
    }
}