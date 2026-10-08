import java.io.*;
public class CardinalDirections {
    static class Cell {
        int x;
        int y;
        int direction; // 1 = left, 2 = right, 3 = up, 4 = down
        boolean visited;

        Cell(int x, int y, int direction, boolean visited) {
            this.x = x;
            this.y = y;
            this.visited = visited;
            this.direction = direction;
        }
    }
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int k = Integer.parseInt(br.readLine());

        Cell [][] arr = new Cell[n][n];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                int temp = i*j + i + j + j;
                temp %= k;
                Cell cell = new Cell(i,j,temp,false);
                arr[i][j] = cell;
            }
        }

    }
}
