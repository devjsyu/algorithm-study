import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        String S = br.readLine();

        int[] dp = new int[N + 1];
        int INF = Integer.MAX_VALUE;
        Arrays.fill(dp, INF);
        dp[0] = 0;

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= 3; j++) {
                if (i - j < 0) break;

                String sub = S.substring(i - j, i);

                if (sub.charAt(0) == '0') continue;

                int num = Integer.parseInt(sub);
                if (num >= 1 && num <= 641) {
                    dp[i] = Math.min(dp[i], dp[i - j] + 1);
                }
            }
        }

        System.out.println(dp[N]);
    }
}