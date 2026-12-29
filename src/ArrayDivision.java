import java.util.*;
import java.io.*;
public class ArrayDivision {
    public static void main(String [] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);

        StringTokenizer st = new StringTokenizer(br.readLine());   

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int [] arr = new int[n];
        st = new StringTokenizer(br.readLine());   

        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        long l = 0; 
        long r = Long.MAX_VALUE;
        long minCand = r;
        while(l <= r) {
            long candidate = (r-l)/2 + l;
            boolean valid = isValid(arr, candidate, k);
            if(valid) {
                r = candidate -1;
                minCand = Math.min(minCand, candidate);
            } else {
                l = candidate+1;
            }
        }
        pw.println(minCand);
        
        pw.close();
    }
    public static boolean isValid(int [] arr, long maxSum, int k) {
        // int pivot = arr[0];
        long total = 0;
        int count = 1;
        int n = arr.length;
        for(int i = 0; i < n; i++) {
            if(arr[i] > maxSum) return false;
            if(total+arr[i] > maxSum) {
                if(count < k) {
                    total = arr[i];
                    count++;
                } else return false;
            } else total += arr[i];
        }
        return count <= k;
    }
}