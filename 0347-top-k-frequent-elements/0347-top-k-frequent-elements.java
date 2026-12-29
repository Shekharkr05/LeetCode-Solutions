class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n=nums.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<Map.Entry<Integer,Integer>> list=new ArrayList<>(map.entrySet());
         list.sort((a, b) ->Integer.compare(b.getValue(), a.getValue()));
        int arr[]=new int[k];
        int t=0;
        for( Map.Entry<Integer,Integer> i:list){
            if(t==k)break;
            else arr[t++]=i.getKey();
        }
        return arr;
    }
}