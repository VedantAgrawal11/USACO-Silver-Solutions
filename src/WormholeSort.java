import java.io.*;
import java.util.*;
public class WormholeSort {
    public static void main(String [] args) throws IOException {
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);
        BufferedReader br = new BufferedReader(new FileReader("wormsort.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("wormsort.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());

        WormCell [] arr = new WormCell[n];
        for(int i = 0; i < n; i++) {
            arr[i] = new WormCell(Integer.parseInt(st.nextToken()), i);
        }
        

        Wormhole [] wormholes = new Wormhole[m];
        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken())-1;
            int y = Integer.parseInt(st.nextToken())-1;
            int w = Integer.parseInt(st.nextToken());
            wormholes[i] = new Wormhole(x, y, w);
            arr[x].pointers.add(new Wormhole(x, y, w));
            arr[y].pointers.add(new Wormhole(y, x, w));
        }

        Arrays.sort(wormholes);
        int l = 0;
        int r = m-1;
        int max = -1; // max width of a valid thing
        if(valid(arr, wormholes[r].width + 1)) {
            pw.println(max);
            pw.close();
            return;
        }
        while(l <= r) {
            int mid = (r-l)/2 + l;
            int candidate = wormholes[mid].width;
            boolean valid = valid(arr, candidate);
            if(valid) {
                max = Math.max(candidate, max);
                l = mid +1;
            } else {
                r = mid-1;
            }
        }
        
        pw.println(max);
        pw.close();
    }
    public static boolean valid(WormCell [] arr, int w) {
        int n = arr.length;
        int islandNum = 0;
        for(int i = 0; i < n; i++) {
            if(arr[i].visited == true) continue;
            islandNum++;
            arr[i].visited = true;
            arr[i].island = islandNum;
            Queue<WormCell> q = new ArrayDeque<>();
            q.add(arr[i]);
            while(!q.isEmpty()) {
                WormCell cur = q.poll();
                int isl = cur.island;
                for(Wormhole x : cur.pointers) {
                    if(x.width >= w) {
                        if(arr[x.b].visited == true) continue;
                        q.add(arr[x.b]);
                        arr[x.b].visited = true;
                        arr[x.b].island = isl;
                    }
                }
            }
        }

        for(int i = 0; i < n; i++) {
            arr[i].visited = false;
        }

        for(int i = 0; i < n; i++) {
            if(arr[i].island != arr[arr[i].num-1].island) {
                return false;
            }
        }

        return true;
    }
    
}
class WormCell {
    public int num;
    public int pos;
    public boolean visited;
    public int island;
    public List<Wormhole> pointers;
    public WormCell(int n, int p) {
        num = n;
        pos = p;
        visited = false;
        pointers = new ArrayList<>();
        island = -1;
    }
}
class Wormhole implements Comparable<Wormhole> {
    public int a;
    public int b;
    public int width;
    public Wormhole(int x, int y, int w) {
        a = x;
        b = y;
        width = w;
    }

    public int compareTo(Wormhole b) {
        return this.width-b.width;
    }
}