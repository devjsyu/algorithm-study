class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();

        int[][] dp = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    dp[i][j] = 1;
                } else {
                    dp[i][j] = Integer.MIN_VALUE;
                }                
            }
        }

        int max = 1;
        int targetI = 0;
        int targetJ = 0;

        for (int i = n - 2; i >= 0; i--) {
            for (int j = i + 1; j < n; j++) {
                if (s.charAt(i) != s.charAt(j)) {
                    continue;
                }
                
                if (j - i == 1) {
                    dp[i][j] = 2;
                } else if (j - i > 1 && dp[i + 1][j - 1] > 0) {
                    dp[i][j] = dp[i + 1][j - 1] + 2;
                }
                
                if (dp[i][j] > max) {
                    max = dp[i][j];
                    targetI = i;
                    targetJ = j;
                }
            }
        }

        return s.substring(targetI, targetJ + 1);
    }
}