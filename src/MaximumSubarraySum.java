import java.io.*;
import java.util.StringTokenizer;
public class MaximumSubarraySum {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());   
        
        int [] arr = new int[n];
        
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        int a = 0;
        int b = 0;
        long cur = arr[a];
        long max = arr[a];
        //System.out.println(cur);
        while(b < n - 1) {
            if(cur <= 0) {
                if(a < b) {
                    cur -= arr[a];                
                    a++;
                } else {
                    cur -= arr[a];                
                    a++;
                    b++;
                    cur += arr[b];
                }
                
            } else {
                b++;
                cur += arr[b];
                
            }
            max = Math.max(cur, max);
        }
        
        System.out.println(max);
    }
}