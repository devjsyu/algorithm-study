import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int X = Integer.parseInt(br.readLine());
        int N = Integer.parseInt(br.readLine());
        
        for (int i = 0; i < N; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            X -= Integer.parseInt(st.nextToken()) * Integer.parseInt(st.nextToken());
        }

        String isAccurate = X == 0 ? "Yes" : "No";
        
        System.out.println(isAccurate);
    }
}