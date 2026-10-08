import java.io.*;
import java.util.StringTokenizer;
public class SubarraySumsOne {
    public static void main(String[] args) throws IOException {
        // Scanner scanner = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());
        int [] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int l = 0;
        int r = 0;
        int sum = arr[0];
        int count = 0;
        while(r <= n-1) {
            if(sum < x) {
                if(r == n-1) break;
                r++;
                sum += arr[r];
            } else if(sum == x) {
                count++;
                sum -= arr[l];
                l++;
                if(r == n-1) break;
                r++;
                sum += arr[r];
            } else {
                sum -= arr[l];
                l++;
            }
        }
        System.out.println(count);
        br.close();
    }
}
