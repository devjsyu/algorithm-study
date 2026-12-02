class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int[][] dp = new int[m + 1][n + 1];

        for (String str : strs) {
            int zero = 0;
            int one = 0;

            // 현재 문자열의 0과 1 개수 계산
            for (char c : str.toCharArray()) {
                if (c == '0') {
                    zero++;
                } else {
                    one++;
                }
            }

            // 0과 1의 사용량을 역순으로 탐색
            for (int i = m; i >= zero; i--) {
                for (int j = n; j >= one; j--) {
                    dp[i][j] = Math.max(
                        dp[i][j],
                        dp[i - zero][j - one] + 1
                    );
                }
            }
        }

        return dp[m][n];
    }
}