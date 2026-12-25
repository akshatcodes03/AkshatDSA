class Solution {
    public int minimumAverageDifference(int[] nums) {

        long a = 0;
        long b = 0;
        long c = Long.MAX_VALUE;
        int ans = 0;

        // Calculate total sum
        for (int num : nums) {
            a += num;
        }

        // Traverse array
        for (int i = 0; i < nums.length; i++) {

            b += nums[i];

            long rightSum = a - b;

            long lavg = b / (i + 1);

            long ravg = 0;

            if (i != nums.length - 1) {
                ravg = rightSum / (nums.length - i - 1);
            }

            long diff = Math.abs(lavg - ravg);

            if (diff < c) {
                c = diff;
                ans = i;
            }
        }

        return ans;
    }
}