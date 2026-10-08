import java.io.*;
import java.util.*;
public class CountingRooms {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        char [][] arr = new char[n][m];
        Queue<int []> q = new LinkedList<>();
        boolean bool = true;
        boolean [][] visited = new boolean[n][m];
        for(int i = 0; i < n; i++) {
            String s = br.readLine();
            // System.out.println("hello " + s);
            for(int j = 0; j < m; j++) {
                arr[i][j] = s.charAt(j);
                // System.out.println(s.charAt(j)+" hello");
                
                if(arr[i][j] == '.' && bool) {
                    int [] ind = {i,j};
                    q.add(ind);
                    bool = false;
                    visited[i][j] = false; 
                } else if (arr[i][j] == '.') {
                    visited[i][j] = false;
                } else {
                    visited[i][j] = true;
                }
            }
        }
        /*
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                System.out.print(visited[i][j] + " ");
            }
            System.out.println();
        }
        */
        int count = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(visited[i][j]) {
                    continue;
                }
                
                int [] ind = {i,j};
                q.add(ind);
                // System.out.println("Restarting from: " + q.peek()[0] + " " + q.peek()[1]);
                
                while(q.peek() != null) {
                    int y = q.peek()[0];
                    int x = q.peek()[1];
                    visited[y][x] = true;

                    // System.out.println("currently exploring: " + q.peek()[0] + " " + q.peek()[1]);

                    q.poll();
                    
                    if(y != 0 && !visited[y-1][x]) {
                        int [] index = {y-1,x};
                        q.add(index);
                        visited[y-1][x] = true;
                    } 
                    if(y != n-1 && !visited[y+1][x]) {
                        int [] index = {y+1,x};
                        q.add(index);
                        visited[y+1][x] = true;
                    }
                    if(x != 0 && !visited[y][x-1]) {
                        int [] index = {y,x-1};
                        q.add(index);
                        visited[y][x-1] = true;
                    }
                    if(x != m-1 && !visited[y][x+1]) {
                        int [] index = {y,x+1};
                        q.add(index);
                        visited[y][x+1] = true;
                    }
                }
                count++;
                // System.out.println("curent count: " + count);
                
            }
        }
        System.out.println(count);
    }
}
// add, peek, poll
/*
        5 8
        ########
        #..#...#
        ####.#.#
        #..#...#
        ########

*/