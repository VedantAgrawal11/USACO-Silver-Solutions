import java.io.*;
import java.util.*;
public class SubarraySumsTwo {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        PrintWriter pw = new PrintWriter(System.out);

        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        int [] arr = new int[n];
        long [] prefix = new long[n];
        long sum = 0;

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            sum += arr[i];
            prefix[i] = sum;
        }

        Map<Long, Long> hm = new HashMap<>();
        long count = 0;
        hm.put((long) x, (long) 1);

        for(int i = 0; i < n; i++) {
            if(hm.containsKey(-x+prefix[i]) || hm.containsKey(x + prefix[i])) {
                count += hm.get(-x+prefix[i]);
                hm.put(prefix[i], hm.get(prefix[i]) + 1);
            }else {
                if(prefix[i] > x) hm.put((long) (prefix[i] - x), (long) 1);
                else hm.put((long) (x+prefix[i]), (long) 1);
            }
        }
        
        pw.println(count);
        pw.close();
    }
}