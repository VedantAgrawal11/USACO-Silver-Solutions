import java.io.*;
import java.util.*;

public class FencePlanning {
    /*
    1. BFS on all the islands and keep track of a singular node on each island
    2. For each island, find min x, max x, min y, max y and calculate perimeter
    3. Print min perimeter out of all of the islands
    */

    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("fenceplan.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("fenceplan.out"));
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        FenceCow [] arr = new FenceCow[n+1];
        for(int i = 1; i <= n; i++) {
            st = new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());

            arr[i] = new FenceCow(x, y);
        }

        for(int i = 0; i < m; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            arr[a].moos.add(arr[b]);
            arr[b].moos.add(arr[a]);
        }
        List<FenceCow> islands = new ArrayList<>();
        for(int i = 1; i <= n; i++) {
            if(arr[i].visited == true) continue;
            Queue<FenceCow> q = new ArrayDeque<>();

            arr[i].visited = true;
            q.add(arr[i]);
            islands.add(arr[i]);
            while(!q.isEmpty()) {
                FenceCow c = q.poll();
                for(FenceCow temp : c.moos) {
                    if(temp.visited == true) continue;
                    temp.visited = true;
                    q.add(temp);
                }
            }
        }

        for(int i = 1; i <= n; i++) {
            arr[i].visited = false;
        }
        int minPerimeter = Integer.MAX_VALUE;
        for(FenceCow fc : islands) {
            // System.out.println("current island is " + fc.x + " " + fc.y);
            Queue<FenceCow> q = new ArrayDeque<>();
            q.add(fc);

            int curPerimeter = 0;

            int minX = Integer.MAX_VALUE;
            int minY = Integer.MAX_VALUE;

            int maxX = -1;
            int maxY = -1;

            while(!q.isEmpty()) {
                FenceCow c = q.poll();
                for(FenceCow temp : c.moos) {
                    if(temp.visited == true) continue;
                    temp.visited = true;
                    q.add(temp);

                    minX = Math.min(minX, temp.x);
                    minY = Math.min(minY, temp.y);

                    maxX = Math.max(maxX, temp.x);
                    maxY = Math.max(maxY, temp.y);

                }
            }

            curPerimeter = (maxX-minX)*2 + (maxY-minY)*2;
            // System.out.printf("maxx%d, minx%d, maxy%d, miny%d\n", maxX, minX, maxY, minY);
            minPerimeter = Math.min(curPerimeter, minPerimeter);
        }
        pw.println(minPerimeter);
        pw.close();
        br.close();
    }

}
class FenceCow {
    public int x;
    public int y;
    public List<FenceCow> moos;
    public boolean visited;
    public FenceCow(int x, int y) {
        this.x = x;
        this.y = y;
        moos = new ArrayList<>();
        visited = false;
    }

}
