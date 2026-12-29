class Solution {
    public int maxProduct(int[] nums) {
        int maxProduct = nums[0];
        int minProduct = nums[0];
        int largestEver = nums[0];

        for (int i = 1; i < nums.length; i++) {
            int k = nums[i];
            int a = maxProduct * nums[i];
            int b = minProduct * nums[i];

            maxProduct = Math.max(k, Math.max(a, b));
            minProduct = Math.min(k, Math.min(a, b));

            largestEver = Math.max(largestEver, maxProduct);
        }

        return largestEver;
    }
}