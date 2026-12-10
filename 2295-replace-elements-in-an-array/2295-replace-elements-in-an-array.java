class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0; i<n; i++)
        {
            mp.put(nums[i],i);
        }
        for(int i=0; i<operations.length; i++)
        {
            int ov = operations[i][0];
            int nv = operations[i][1];
            if(mp.containsKey(ov))
            {
                int ind = mp.get(ov);
                nums[ind] = nv;
                mp.put(nums[ind],ind);
            }
        }
        return nums;
        
    }
}