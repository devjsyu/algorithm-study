import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        String S = br.readLine();

        boolean[] dp = new boolean[N + 1];
        dp[1] = true;

        for (int i = 2; i <= N; i++) {
            dp[i] = S.charAt(i - 1) == '_' && (dp[i - 1] || (i - K > 0 && dp[i - K]));
        }

        String answer = dp[N] ? "YES" : "NO";

        System.out.println(answer);
    }
}