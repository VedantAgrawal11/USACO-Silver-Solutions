import java.io.*;
import java.util.StringTokenizer;
public class SubsequencesSummingToSevens {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("div7.in"));
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        PrintWriter pw = new PrintWriter(new FileWriter("div7.out"));
        // PrintWriter pw = new PrintWriter(System.out);
        int n = Integer.parseInt(st.nextToken());
        int[] arr = new int[n];
        
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }

        long[] prefix = new long[n+1];
        long sum = 0;

        for(int i = 0; i < n; i++) {
            sum += arr[i];
            prefix[i+1] = sum;
        }

        long max = 0;
        long [] residue = new long [n+1];

        for(int i = 1; i <= n; i++) {
            residue[i] = prefix[i]%7;
        }

        for(int i = 0; i < 7; i++) {
            int cur = 0;
            int l = 0;
            int r = n;

            while(l < r) {
                if(residue[l] != i) l++;
                if(residue[r] != i) r--;
                if(residue[r] == i && residue[l] == i) break;
            }

            max = Math.max(max, r-l);
        }

        pw.println(max);
        br.close();
        pw.close();
    }
}