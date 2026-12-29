import java.io.*;
import java.util.*;
public class MaximumMedian {
    public static void main(String [] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int [] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
            
        }

        if(n == 1) {
            System.out.println(arr[0] + k);
            return;
        }

        Arrays.sort(arr);

        long med = arr[arr.length/2];
        long l = med;
        long r = k + med;
        long candidate = 0;
        // int c = 0;
        long max = -1; // measures max median. 
        while(l <= r) {
            // System.out.println("max: " + max);
            candidate = (r-l)/2 + l;
            long x = findCost(arr, candidate);
            // System.out.println("r, l, x: " + r + " " + l + " " + x);
            if(x > k) {
                r = candidate-1;
            } else if(x < k) {
                l = candidate + 1;
                max = Math.max(max, candidate);
            } else {
                max = candidate;
                break;
            }
            
        }
        System.out.println(max);
    }

    public static long findCost(int [] arr, long target) {
        int mid = arr.length/2;
        long cost = 0;
        for(int i = mid; i < arr.length; i++) {
            if(arr[i] < target) cost += (target-arr[i]);
        }
        return cost;
    }
}
