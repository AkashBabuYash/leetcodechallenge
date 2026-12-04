class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        Set<Integer> s = new HashSet<>();

        long max = 0;
        long sum = 0;
        int idx = 0;

        for (int i = 0; i < nums.length; i++) {

            while ((s.contains(nums[i])) || i - idx + 1 > k) {
                s.remove(nums[idx]);
                sum -= nums[idx];
                idx++;
            }

            s.add(nums[i]);
            sum += nums[i];

            if (i - idx + 1 > k) {
                s.remove(nums[idx]);
                sum -= nums[idx];
                idx++;
            }

            if (i - idx + 1 == k) {
                max = Math.max(max, sum);
            }
        }

        return max;
    }
}