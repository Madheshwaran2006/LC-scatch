class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n];
        int[] suff = new int[n];
        pre[0] = nums[0];
        suff[n-1] = nums[n-1];
        for(int i=1; i<n; i++)
        {
            pre[i] = pre[i-1]+nums[i];
        }
        long min = Integer.MAX_VALUE;
        long minindex = Integer.MAX_VALUE;
        for(int i=0; i<n; i++)
        {
            long leftAvg = pre[i] / (i + 1);
            long rightAvg = (i == n - 1) ? 0 : (pre[n - 1] - pre[i]) / (n - i - 1);
            long diff = Math.abs(leftAvg - rightAvg);
            if(diff<min)
            {
                min = diff;
                minindex = i;
            }

        }
        return (int)minindex;
    }
}