/**
definition
    dp[i]: int i를 이루는 퍼펙트스퀘어 개수 최솟값

base case
    i가 퍼펙트스퀘어일 때, dp[i] = 1
 */
class Solution {
    public int numSquares(int n) {
        int[] dp = new int[n + 1]; // 1-indexed

        int sqrt = (int) Math.sqrt(n);
        for (int i = 1; i <= n; i++) {
            dp[i] = i;
            for (int j = 1; j <= sqrt; j++) {
                int perfectSquare = j * j;
                if (i == perfectSquare) {
                    dp[i] = 1;
                } 
                
                if (i - perfectSquare > 0) {
                    dp[i] = Math.min(dp[i], dp[i - perfectSquare] + 1);
                }
            }
        }

        return dp[n];
    }
}