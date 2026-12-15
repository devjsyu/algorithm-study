/**
definition
    dp[i]: int i를 이루는 퍼펙트스퀘어 개수 최솟값

base case
    i가 퍼펙트스퀘어일 때, dp[i] = 1
 */
class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            dp[i] = i;
            for (int j = 1; j * j <= i; j++) {
                dp[i] = Math.min(dp[i], dp[i - j * j] + 1);
            }
        }

        return dp[n];
    }
}