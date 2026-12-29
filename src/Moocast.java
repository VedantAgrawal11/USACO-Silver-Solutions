import java.io.*;
import java.util.*;
public class Moocast {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("moocast.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("moocast.out"));
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        MooCow [] arr = new MooCow[n];

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int p = Integer.parseInt(st.nextToken());

            arr[i] = new MooCow(a, b, p);
        }

        for(int i = 0; i < n; i++) {
            MooCow c = arr[i];
            for(int j = 0; j < n; j++) {
                if(j == i) continue;
                MooCow d = arr[j];
                double distance = Math.sqrt((d.x - c.x)*(d.x - c.x) + (d.y-c.y)*(d.y-c.y));
                if(distance <= c.power) {
                    // System.out.println("distance between cow " + (i+1) + " and cow " + (j+1) + " is " + distance);
                    c.reachable.add(d);
                }        
            }
        }

        int maxCows = 1;    

        for(int i = 0; i < n; i++) {
            int temp = numCows(arr, i);
            // System.out.println("cow " + (i+1 )+ " can reach: " + temp + " cows");
            maxCows = Math.max(temp, maxCows);
        }

        pw.println(maxCows);
        pw.close();
        br.close();
    }

    public static int numCows(MooCow [] arr, int ind) {
        Queue<MooCow> q = new ArrayDeque<>();
        q.add(arr[ind]);
        arr[ind].reached = true;
        int numCows = 1;
        while(!q.isEmpty()) {
            MooCow c = q.poll();
            for(MooCow x : c.reachable) {
                if(x.reached == true) continue;
                // System.out.println("Reached cow " + x.x);
                q.add(x);
                numCows++;
                x.reached = true;
            }
        }

        for(int i = 0; i < arr.length; i++) {
            arr[i].reached = false;
        }

        return numCows;
    }
}
class MooCow {
    public int x;
    public int y;
    public int power;
    public List<MooCow> reachable;
    public boolean reached;
    public MooCow(int x, int y, int power) {
        this.x = x;
        this.y = y;
        this.power = power;
        reachable = new ArrayList<>();
        reached = false;
    }
}