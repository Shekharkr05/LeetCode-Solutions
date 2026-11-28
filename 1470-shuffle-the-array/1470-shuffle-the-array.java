class Solution {
    public int[] shuffle(int[] nums, int n) {
        ArrayList<Integer> list=new ArrayList<>();
        int x=1;
        for(int i=0;i<n;i++)list.add(nums[i]);
        for(int i=n;i<nums.length;i++){
            list.add(x,nums[i]);
            x+=2;

        }
        x=0;
        for(int k:list)nums[x++]=k;
        return nums;
        
    }
}