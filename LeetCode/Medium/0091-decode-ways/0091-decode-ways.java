/**
Running Sum DP
 */
class Solution {
    public int numDecodings(String s) {
        int n = s.length();

        if (n < 2) {
            return s.charAt(0) - '0' > 0 && s.charAt(0) - '0' <= 9 ? 1 : 0;
        }

        int[] dp = new int[n + 1];
        dp[1] = s.charAt(0) - '0' > 0 && s.charAt(0) - '0' <= 9 ? 1 : 0;
        if (dp[1] > 0 && s.charAt(1) - '0' > 0 && s.charAt(1) - '0' <= 9) {
            dp[2] += dp[1];
        }
        
        int temp = Integer.parseInt(s.substring(0, 2));
        if (temp >= 10 && temp <= 26) {
            dp[2] += 1;
        } 

        for (int i = 3; i <= n; i++) {
            // 1자릿수
            int oneDigit = s.charAt(i - 1) - '0';
            if (oneDigit > 0 && oneDigit <= 9) {
                dp[i] += dp[i - 1];
            }

            // 2자릿수
            int twoDigit = (s.charAt(i - 2) - '0') * 10 + s.charAt(i - 1) - '0';
            if (twoDigit >= 10 && twoDigit <= 26) {
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];
    }
}