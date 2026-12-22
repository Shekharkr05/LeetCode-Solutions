class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> map=new HashMap<>();
        for(var i:s.toCharArray())map.put(i,map.getOrDefault(i,0)+1);
        int n=map.size();
        if(k==n)return 0;
        int arr[]=new int[n];
        int x=0;
        for(var i:map.keySet())arr[x++]=map.get(i);
        Arrays.sort(arr);
        int sum=0;
        for(var i=0;i<n-k;i++)sum+=arr[i];
        return sum;
        
    }
}