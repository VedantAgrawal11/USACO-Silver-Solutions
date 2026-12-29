import java.io.*;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;
public class SubarrayDivisibility {
    public static void main(String [] args) throws IOException { 
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        PrintWriter pw = new PrintWriter(System.out);
        int n = Integer.parseInt(st.nextToken());

        int [] arr = new int [n];
        st = new StringTokenizer(br.readLine());

        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        long [] prefix = new long [n+1];

        for(int i = 0; i < n; i++) {
            prefix[i+1] = prefix[i] + arr[i];
        }

        long [] residue  = new long [n+1];
        for(int i = 1; i <= n; i++) {
            residue[i] = prefix[i] % n;
            if(residue[i] < 0) residue[i] += n;
        }

        Map<Long, Integer> hm = new HashMap<>();
        long count = 0;

        for(int i = 0; i <= n; i++) {
            if(hm.containsKey(residue[i])) {
                count += hm.get(residue[i]);
                hm.put(residue[i], hm.get(residue[i])+1);
            } else {
                hm.put(residue[i],1);
            }
        }
        pw.println(count);
        pw.close();
    }
}