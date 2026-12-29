import java.util.*;
import java.io.*;
public class AngryCows {
    public static void main(String [] args) throws IOException {
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);

        BufferedReader br = new BufferedReader(new FileReader("angry.in"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        PrintWriter pw = new PrintWriter(new FileWriter("angry.out"));        

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        
        int [] arr = new int[n];

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);

        int l = 0;
        int r = arr[arr.length-1];

        int minR = Integer.MAX_VALUE;

        while(l <= r) {
            int candidate = (r-l)/2 + l; // current range that is being tested
            int x = cost(arr, candidate); // number of cows that range takes 
            if(x > k) {
                l = candidate+1; // If range takes too many cows, increase range
            } else {
                minR = Math.min(minR, candidate); 
                r = candidate-1; // keep decreasing range until you no longer can support n cows. 
            }
            // System.out.printf("candidate: %d, cost: %d, minR: %d\n", candidate, x, minR);
        }

        pw.println(minR);
        // pw.println("cost of candidate 2 is: " + cost(arr, 2));
        pw.close();
        br.close();
    }

    public static int cost(int [] arr, int range) {
        int n = arr.length;
        int cows = 0;
        int pivot = range+arr[0];
        for(int i = 0; i < n; i++) {
            while(i < n && Math.abs(arr[i] - pivot) <= range) {
                i++; 
            }
            if(i < n) pivot = arr[i]+range;
            i--;
            cows++;
        }
        return cows;
    }
}
