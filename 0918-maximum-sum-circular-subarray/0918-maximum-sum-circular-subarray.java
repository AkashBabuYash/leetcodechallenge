class Solution {
    public int maxSubarraySumCircular(int[] nums) {

        int n = nums.length;

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;

        int currMax = 0;
        int currMin = 0;
        int total = 0;

        for(int i = 0; i < n; i++) {

            total += nums[i];

            currMax = Math.max(nums[i], currMax + nums[i]);
            max = Math.max(max, currMax);

            currMin = Math.min(nums[i], currMin + nums[i]);
            min = Math.min(min, currMin);
        }

        if(max < 0) {
            return max;
        }

        return Math.max(max, total - min);
    }
}