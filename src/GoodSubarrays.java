import java.io.*;
import java.util.*;
public class GoodSubarrays {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine());

        for(int a = 0; a < t; a++) {
            int n = Integer.parseInt(br.readLine());

            long [] prefix = new long[n+1];
            int [] arr = new int [n];

            String line = br.readLine();
            for(int i = 0; i < n; i++) {
                arr[i] = line.charAt(i) - '0' -1;
                prefix[i+1] = prefix[i] + arr[i];
            }

            Map<Long, Integer> hm = new HashMap<>();
            long count = 0;
            for(int i = 0; i <= n; i++) {
                if(hm.containsKey(prefix[i])) {
                    count += hm.get(prefix[i]);
                    hm.put(prefix[i], hm.get(prefix[i]) + 1);
                } else {    
                    hm.put(prefix[i], 1);
                }
            }
            
            System.out.println(count); 
        }
    }
}    
