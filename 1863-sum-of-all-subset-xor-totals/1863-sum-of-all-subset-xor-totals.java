class Solution {
    int sum=0;
    public int subsetXORSum(int[] nums) {
        
        subSequence(0,nums,new ArrayList<Integer>() );
        return sum;
    }
    void subSequence(int indx,int nums[], ArrayList<Integer> list){
        if(indx==nums.length){
            if(list.size()==0)sum+=0;
        else {
            int xor=0;
            for(int i=0;i<list.size();i++)xor=list.get(i)^xor;
            sum+=xor;
        }
       
        return;
        }
        list.add(nums[indx]);
        subSequence(indx+1,nums,list);
        list.remove(list.size()-1);
        subSequence(indx+1,nums,list);

    }
}