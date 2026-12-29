import java.io.*;
import java.util.*;
public class ClosingTheFarm {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("closing.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("closing.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());

        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int [] arr = new int[n];
        Map<Integer, Barn> hm = new HashMap<>();


        for(int i = 1; i <= n; i++) {
            hm.put(i, new Barn(i));
        }

        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            hm.get(a).paths.add(b);
            hm.get(b).paths.add(a);
        }

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = Integer.parseInt(st.nextToken());
        }


        Queue<Integer> q = new ArrayDeque<>();
        q.add(1);
        hm.get(1).visited = true;
        while(!q.isEmpty()) {
            int a = q.poll();
            for(int x : hm.get(a).paths) {
                if(hm.get(x).visited == true) continue;
                // io.println("adding this node to the bfs next: " + x);
                hm.get(x).visited = true;
                q.add(x);
            }
        }

        boolean boo = true;
        for(int j = 1; j <= n; j++) {
            if(hm.get(j).visited == false) {

                pw.println("NO");
                boo = false;
                break;
            }
        }
        if(boo) pw.println("YES");
        for(int j = 1; j <= n; j++) {
            hm.get(j).visited = false;      
        }   
        Set<Integer> removed = new HashSet<>();
        for(int i = 1; i < n; i++) {
            removed.add(arr[i-1]);
            int k = 1;

            for(; k <= n; k++) {
                if(!removed.contains(k)) break;
            }

            q.add(k);
            hm.get(k).visited = true;
            while(!q.isEmpty()) {
                int a = q.poll();
                for(int x : hm.get(a).paths) {
                    if(hm.get(x).visited == true || removed.contains(x)) continue;
                    // io.println("adding this node to the bfs next: " + x);
                    hm.get(x).visited = true;
                    q.add(x);
                }
            }

            boolean bool = true;
            for(int j = 1; j <= n; j++) {
                if(removed.contains(j)) continue;
                if(hm.get(j).visited == false) {
                     pw.println("NO");
                     bool = false;
                     break;
                }
            }
            
            if(bool) pw.println("YES");

            for(int j = 1; j <= n; j++) {
                hm.get(j).visited = false;      
            }            
        }
        pw.close();
        br.close();
    }
}

class Barn {
    public List<Integer> paths;
    public int num;
    public boolean visited;
    public Barn(int n) {
        num = n;
        paths = new ArrayList<>();
        visited = false;
    }

}