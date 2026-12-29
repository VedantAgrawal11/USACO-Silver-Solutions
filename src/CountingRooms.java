import java.util.*;
import java.io.*;
public class CountingRooms {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st  = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // int [][] arr = new int[n][m];

        RoomCell [][] cells = new RoomCell[n][m];

        for(int i = 0; i < n; i++) {
            String s = br.readLine();
            for(int j = 0; j < m; j++) {
                // arr[i][j] = (s.charAt(i) == '#') ? 0 : 1;
                cells[i][j] = new RoomCell(j, i);
                if(s.charAt(j) == '#') {
                    cells[i][j].visited = true;
                } 
            }
        }
        int rooms = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                Queue<RoomCell> q = new ArrayDeque<>(); 
                if(cells[i][j].visited == true) continue;
                q.add(cells[i][j]);
                cells[i][j].visited = true;
                rooms++;
                while(!q.isEmpty()) {
                    RoomCell cur = q.poll();
                    // System.out.println("x, y: " + cur.x + " " + cur.y + " rooms: " + rooms);
                    int x = cur.x;
                    int y = cur.y;
                    if(y != 0) {
                        if(cells[y-1][x].visited == false) {
                            q.add(cells[y-1][x]);
                            cells[y-1][x].visited = true;
                        }
                    }
                    if(x != 0) {
                        if(cells[y][x-1].visited == false) {
                            q.add(cells[y][x-1]);
                            cells[y][x-1].visited = true;
                        }
                    }
                    if(y != n-1) {
                        if(cells[y+1][x].visited == false) {
                            q.add(cells[y+1][x]);
                            cells[y+1][x].visited = true;
                        }
                    }
                    if(x != m-1) {
                        if(cells[y][x+1].visited == false) {
                            q.add(cells[y][x+1]);
                            cells[y][x+1].visited = true;
                        }
                    }
                }
            }
        }
        pw.println(rooms);
        pw.close();
    }

}
class RoomCell {
    public int x;
    public int y;
    public boolean visited;
    public RoomCell(int x, int y) { 
        this.x = x;
        this.y = y;
        visited = false;
    }

}