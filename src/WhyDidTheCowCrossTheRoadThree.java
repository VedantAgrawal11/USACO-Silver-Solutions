import java.io.*;
import java.util.*;
public class WhyDidTheCowCrossTheRoadThree {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        // BufferedReader br = new BufferedReader(new FileReader("countcross.in"));
        // PrintWriter pw = new PrintWriter(new FileWriter("countcross.out"));

        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        int r = Integer.parseInt(st.nextToken());

        int [][] roads = new int[r][4];

        for(int i = 0; i < r; i++) {    
            st = new StringTokenizer(br.readLine());
            for(int j = 0; j < 4; j++) {
                roads[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        


        pw.close();
    }

}
class CowCell {
    public int r;
    public int c;
    public boolean visited;
    public List<Road> roads;
    public CowCell(int y, int x) {
        this.r = y;
        this.c = x;
        roads = new ArrayList<>();
        visited = false;
    }
}
class Road {
    public CowCell a;
    public CowCell b;
    public Road(CowCell a, CowCell b) {
        this.a = a;
        this.b = b;
    }
}