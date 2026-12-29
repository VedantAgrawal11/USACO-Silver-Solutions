import java.io.*;
import java.util.*;
public class GCDOnBlackboard {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());

        long [] arr = new long[n];

        for(int i = 0; i < n; i++) {
            arr[i] = Long.parseLong(st.nextToken());
        }

        Arrays.sort(arr);

        long [] prefix = new long[n];
        prefix[0] = 1;
        for(int i = 1; i < n; i++) {
            long gcd = gcd(arr[i-1], arr[i]);
            if(gcd == prefix[i-1]) {
                prefix[i] = gcd;
            } else {
                if(prefix[i-1] > gcd) prefix[i] = gcd(prefix[i-1], gcd);
                else prefix[i] = gcd(gcd, prefix[i-1]);
            }
        }


        long [] suffix = new long[n];
        suffix[n-1] = 1;

        for(int i = n-1; i >= 0; i--) {
            long gcd = gcd(arr[i], arr[i+1]);
            if(gcd == prefix[i+1]) {
                prefix[i] = gcd;
            } else {
                if(prefix[i+1] > gcd) prefix[i] = gcd(prefix[i+1], gcd);
                else prefix[i] = gcd(gcd, prefix[i+1]);
            }
        }
        long max = 0;
        for(int i = 0; i < n; i++) {
            long a = prefix[i];
            long b = suffix[i+1];

            if(b > a) max = Math.max(max, gcd(a,b));
            else max = Math.max(gcd(a,b), max);
        }
        pw.println(max);
    }
    
    public static long gcd(long a, long b) {
        while(b != 0) {
            long temp = b%a;
            a = b;
            b = temp;
        }
        return a;
    }
}