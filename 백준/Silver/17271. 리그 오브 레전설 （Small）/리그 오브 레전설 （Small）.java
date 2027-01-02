import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] dp = new int[N + 1];
        dp[0] = 1;

        final int NUM = 1_000_000_007;

        for (int i = 1; i <= N; i++) {
            dp[i] += dp[i - 1] % NUM;

            if (i - M >= 0) {
                dp[i] += dp[i - M] % NUM;
            }
        }

        System.out.println(dp[N] % NUM);
    }
}