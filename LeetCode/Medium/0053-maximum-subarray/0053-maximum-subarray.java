class Solution {
    public int maxSubArray(int[] nums) {
        int left = 0;
        int sum = nums[0];
        int max = sum;

        for (int right = 1; right < nums.length; right++) {
            if (sum < 0) {
                left = right;
                sum = nums[right];
            } else {
                sum += nums[right];
            }

            max = Math.max(max, sum);
        }

        return max;
    }
}