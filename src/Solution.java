import java.util.*;
import java.io.*;

public class Solution {

    public static void main(String[] args) throws IOException {
        // For USACO file I/O — change "problem" to the actual problem name
        // BufferedReader br = new BufferedReader(new FileReader("problem.in"));
        // PrintWriter pw = new PrintWriter(new BufferedWriter(new FileWriter("problem.out")));

        // For stdin/stdout (e.g., competitive judge or local testing)
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        // --- Read input ---
        // int n = Integer.parseInt(br.readLine().trim());
        // StringTokenizer st = new StringTokenizer(br.readLine());
        // int a = Integer.parseInt(st.nextToken());
        // int b = Integer.parseInt(st.nextToken());

        // --- Solve ---


        // --- Output ---
        // pw.println(answer);

        pw.flush();
        br.close();
        pw.close();
    }

    // --- Helper Methods ---

    static int[] readIntArray(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = st.countTokens();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = Integer.parseInt(st.nextToken());
        return arr;
    }

    static long[] readLongArray(BufferedReader br) throws IOException {
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = st.countTokens();
        long[] arr = new long[n];
        for (int i = 0; i < n; i++) arr[i] = Long.parseLong(st.nextToken());
        return arr;
    }

    // BFS distance from a source node (0-indexed, undirected graph)
    static int[] bfs(List<List<Integer>> adj, int src, int n) {
        int[] dist = new int[n];
        Arrays.fill(dist, -1);
        Queue<Integer> q = new ArrayDeque<>();
        dist[src] = 0;
        q.add(src);
        while (!q.isEmpty()) {
            int u = q.poll();
            for (int v : adj.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }
        return dist;
    }

    // Union-Find (DSU)
    static int[] parent, rank;

    static void dsuInit(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
    }

    static int find(int x) {
        if (parent[x] != x) parent[x] = find(parent[x]);
        return parent[x];
    }

    static boolean union(int x, int y) {
        x = find(x); y = find(y);
        if (x == y) return false;
        if (rank[x] < rank[y]) { int t = x; x = y; y = t; }
        parent[y] = x;
        if (rank[x] == rank[y]) rank[x]++;
        return true;
    }

    // Binary search: largest index where condition holds (lo..hi inclusive)
    // Replace the lambda with your actual check
    static int binarySearchLast(int lo, int hi, java.util.function.IntPredicate check) {
        int ans = lo - 1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (check.test(mid)) { ans = mid; lo = mid + 1; }
            else hi = mid - 1;
        }
        return ans;
    }

    static final long MOD = 1_000_000_007L;
}
