import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;
public class StickLengths {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int [] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr);
        long median;
        if(n % 2 == 0) {
            median = (arr[n/2] + arr[n/2 + 1])/2;
        } else {
            median = arr[n/2];
        }
        long cost = 0;
        for(int i = 0; i < n; i++) {
            cost += Math.abs(arr[i] - median);
        }
        
        /*
        median++;
        long cost2 = 0;
        for(int i = 0; i < n; i++) {
            cost2 += Math.abs(arr[i] - median);
        }
        */
        System.out.println(cost);
        //else System.out.println(cost2);
    }
}