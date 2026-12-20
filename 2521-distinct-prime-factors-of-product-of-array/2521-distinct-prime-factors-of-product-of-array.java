class Solution {
    public int distinctPrimeFactors(int[] nums) {

        Set<Integer> out = new HashSet<>();

        for (int i = 0; i < nums.length; i++) {

            int num = nums[i];

            for (int j = 2; j * j <= num; j++) {

                if (num % j == 0) {
                    out.add(j);

                    while (num % j == 0) {
                        num = num / j;
                    }
                }
            }

            if (num > 1) {
                out.add(num);
            }
        }

        return out.size();
    }
}