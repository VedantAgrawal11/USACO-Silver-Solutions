import java.util.ArrayDeque;
import java.util.Deque;

class MaxAreaOfIsland {
    class Cell {
        int x;
        int y;
        boolean visited;
        Cell(int x, int y, boolean visited) {
            this.x = x;
            this.y = y;
            this.visited = visited;
        }
    }
    public static void main(String[] args) {
        MaxAreaOfIsland a = new MaxAreaOfIsland();
        int [][] grid = new int[][]
        {
            {0,0,1,0,0,0,0,1,0,0,0,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,1,1,0,1,0,0,0,0,0,0,0,0},
            {0,1,0,0,1,1,0,0,1,0,1,0,0},
            {0,1,0,0,1,1,0,0,1,1,1,0,0},
            {0,0,0,0,0,0,0,0,0,0,1,0,0},
            {0,0,0,0,0,0,0,1,1,1,0,0,0},
            {0,0,0,0,0,0,0,1,1,0,0,0,0}
        };
        System.out.println(a.maxAreaOfIsland(grid));
    }
    public int maxAreaOfIsland(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        if(n == 1 && m == 1) {
            if(grid[0][0] == 1) return 1;
            return 0;
        }
        Cell[][] cells = new Cell[n][m];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == 1) {
                    cells[i][j] = new Cell(i, j, false);
                } else {
                    cells[i][j] = new Cell(i, j, true);
                }
            }
        }
        int maxArea = 0;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(!cells[i][j].visited) {
                    maxArea = Math.max(findArea(cells, n, m,i,j), maxArea);
                }
            }
        }
        return maxArea;
    }
    public int findArea(Cell [][] cells, int n, int m, int startX, int startY) {
        Deque<Cell> q = new ArrayDeque<>();
        q.offerLast(cells[startX][startY]);
        int area = 0;
        while(!q.isEmpty()) {
            Cell cur = q.peekFirst();
            int x = cur.x;
            int y = cur.y;
            if(x != n-1 && !cells[x+1][y].visited) {
                q.offer(cells[x+1][y]);
                cells[x+1][y].visited = true;
                area++;
            } 
            if(x != 0 && !cells[x-1][y].visited) {
                q.offer(cells[x-1][y]);
                cells[x-1][y].visited = true;
                area++;
            }
            if(y != m-1 && !cells[x][y+1].visited) {
                q.offer(cells[x][y+1]);
                cells[x][y+1].visited = true;
                area++;
            }
            if(y != 0 && !cells[x][y-1].visited) {
                q.offer(cells[x][y-1]);
                cells[x][y-1].visited = true;
                area++;
            }
            q.pollFirst();
        }
        return area;
    }
}
// Issue with computing max area. Doesn't work if there is only 1 island of size 1?