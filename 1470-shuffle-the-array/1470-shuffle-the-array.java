class Solution {
    public int[] shuffle(int[] nums, int n) {
        /*ArrayList<Integer> list=new ArrayList<>();
        int x=1;
        for(int i=0;i<n;i++)list.add(nums[i]);
        for(int i=n;i<nums.length;i++){
            list.add(x,nums[i]);
            x+=2;

        }
        x=0;
        for(int k:list)nums[x++]=k;
        return nums;*/
       int[] result = new int[2 * n];
        for (int i = 0; i < n; i++) {
            result[2 * i] = nums[i];       
            result[2 * i + 1] = nums[i + n]; 
        }
        return result;
    }
}

  