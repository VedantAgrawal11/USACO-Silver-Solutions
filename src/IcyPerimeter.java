import java.util.*;
import java.io.*;
public class IcyPerimeter {
    public static void main(String [] args) throws IOException {
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);
        BufferedReader br = new BufferedReader(new FileReader("perimeter.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("perimeter.out"));
        int n = Integer.parseInt(br.readLine());
        IcyCell [][] arr = new IcyCell[n][n];

        for(int i = 0; i < n; i++) {
            String s = br.readLine();
            for(int j = 0; j < n; j++) {
                arr[i][j] = new IcyCell(j, i);
                if(s.charAt(j) == '.'){
                    arr[i][j].visited = true;
                    arr[i][j].wall = true;
                } 
            }
        }
        int maxArea = 0;
        int perim = 0;
        int count = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if(arr[i][j].visited == true) continue;
                Queue<IcyCell> q = new ArrayDeque<>();
                q.add(arr[i][j]);
                arr[i][j].visited = true;
                int curArea = 1;
                int curPerim = 0;
                while(!q.isEmpty()) {
                    IcyCell cur = q.poll();
                    int x = cur.x;
                    int y = cur.y;
                    if(x == 0) curPerim++;
                    if(y == 0) curPerim++;
                    if(x == n-1) curPerim++;
                    if(y == n-1) curPerim++;
                    if(x > 0) {
                        if(arr[y][x-1].visited == false) {
                            curArea++;
                            q.add(arr[y][x-1]);
                            arr[y][x-1].visited = true;

                        } else if(arr[y][x-1].wall == true) {
                            curPerim++;
                        }
                    }
                    if(y > 0) {
                        if(arr[y-1][x].visited == false) {
                            curArea++;
                            q.add(arr[y-1][x]);
                            arr[y-1][x].visited = true;
                        } else if(arr[y-1][x].wall == true) {
                            curPerim++;
                        }
                    }
                    if(x < n-1) {
                        if(arr[y][x+1].visited == false) {
                            curArea++;
                            q.add(arr[y][x+1]);
                            arr[y][x+1].visited = true;
                        } else if(arr[y][x+1].wall == true) {
                            curPerim++;
                        }
                    }
                    if(y < n-1) {
                        if(arr[y+1][x].visited == false) {
                            curArea++;
                            q.add(arr[y+1][x]);
                            arr[y+1][x].visited = true;
                        } else if(arr[y+1][x].wall == true) {
                            curPerim++;
                        }
                    }
                }
                // maxArea = Math.max(maxArea, curArea);
                if(curArea == maxArea) {
                    if(curPerim < perim) {
                        maxArea = curArea;
                        perim = curPerim;
                    }
                } else if(curArea > maxArea) {
                    perim = curPerim;
                    maxArea = curArea;
                }
            }
        }
        pw.println(maxArea + " " + perim);
        pw.close();
    }

}
class IcyCell {
    public int x;
    public int y;
    public boolean visited;
    public boolean wall;
    public IcyCell(int x, int y) {
        this.x = x;
        this.y = y;
        visited = false;
        wall = false;
    }

}