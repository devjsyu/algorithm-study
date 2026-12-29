import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();

        int length = 26;
        int[] indexes = new int[length];
        Arrays.fill(indexes, -1);

        int index = 0;
        for (char c : s.toCharArray()) {
            int i = (int) c - 'a';

            if (indexes[i] == -1) {
                indexes[i] = index;
            }

            index++;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(indexes[i]);

            if (i < length - 1) {
                sb.append(" ");
            }
        }

        System.out.println(sb.toString());
    }
}