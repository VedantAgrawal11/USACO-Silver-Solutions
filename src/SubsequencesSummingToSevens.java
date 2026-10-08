import java.io.*;
import java.util.StringTokenizer;
public class SubsequencesSummingToSevens {
    public static void main(String[] args) throws IOException {
        // BufferedReader br = new BufferedReader(new FileReader("div7.in"));
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        // PrintWriter out = new PrintWriter(new FileWriter("div7.out"));
        PrintWriter out = new PrintWriter(System.out);
        int n = Integer.parseInt(st.nextToken());
        int[] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        long[] prefix = new long[n];
        int sum = 0;

        for(int i = 0; i < n; i++) {
            sum += arr[i];
            prefix[i] = (long)sum;
        }

        long max = 0L;

        for(int i = 0; i < n; i++) {
            long curMax = 0L;

            for(int j = i; j < n; ++j) {
                curMax = (long)(j - i);
                if ((prefix[j] - prefix[i]) % 7L == 0L) {
                    max = Math.max(curMax, max);
                }
            }
        }

        out.println(max);
        br.close();
        out.close();
    }
}