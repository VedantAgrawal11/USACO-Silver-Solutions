import java.util.*;
import java.io.*;
public class CowDanceShow {
    public static void main(String [] args) throws IOException {
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);
        BufferedReader br = new BufferedReader(new FileReader("cowdance.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("cowdance.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int tMax = Integer.parseInt(st.nextToken());
        int [] arr = new int[n];

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int l = 1;
        int r = n;
        int candidate = 0;
        int minK = n;
        while(l <= r) {
            candidate = (r-l)/2 + l;
            int t = findCost(arr, candidate);
            // pw.println("l, r, cand, cost, minK: " + l + " " + r + " " + candidate + " " + t + " " + minK);
            if(t > tMax) {
                l = candidate + 1;
            } else {
                minK = Math.min(minK, candidate);
                r = candidate - 1;
            }
        }

        pw.println(minK);
        pw.close();
    }

    public static int findCost(int [] arr, int k) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int t = 0;
        int i = 0;
        for(; i < k; i++) {
            pq.add(arr[i]);
        }

        // int i = k-1;

        for(; i < arr.length; i++) {
            t = pq.poll();
            pq.add(t + arr[i]);
        }

        while(!pq.isEmpty()) {
            t = pq.poll();
        }

        return t;
    }
}
