class Solution {
    public String sortSentence(String s) {
        s.trim();
        String arr[]=s.split(" ");
        int c=arr.length,k=1;
        StringBuilder b=new StringBuilder();
        while(c>=k){
        for(int i=0;i<arr.length;i++){
            if((arr[i].charAt(arr[i].length()-1))-'0'==k){
                b.append(arr[i].substring(0,arr[i].length()-1)+" ");
                k++;
            }
        }
        }
        return (b+"").substring(0,b.length()-1);
    }
}