import java.util.*;
class NumberOfIslands {
    static class Cell {
        int x;
        int y;
        boolean visited;
        Cell(int x, int y, boolean visited) {
            this.x = x;
            this.y = y;
            this.visited = visited;
        }
    }
    public static void main(String [] args) {
        char[][] grid = {
            {'1','1','1','1','0'},
            {'1','1','0','1','0'},
            {'1','1','0','0','0'},
            {'0','0','0','0','0'}
        };

        System.out.println(numIslands(grid));
    }
    public static int numIslands(char[][] grid) {
        int n = grid.length; 
        int m = grid[0].length;
        int [][] arr = new int[n][m];
        Cell [][] cells = new Cell[n][m];
        int firstX = 0;
        int firstY = 0;
        boolean first = true;
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < m; j++) {
                if(grid[i][j] == '1') {
                    if(first) {
                        firstX = i;
                        firstY = j;
                        first = false;
                    }
                    grid[i][j] = 1;
                    cells[i][j] = new Cell(i, j, false);
                } 
                else { 
                    grid[i][j] = 0; 
                    cells[i][j] = new Cell(i, j, true);
                }
            }
        }
        Deque<Cell> q = new ArrayDeque<>();
        q.offerLast(cells[firstX][firstY]);
        int count = 0;
        for(int a = 0; a < n; a++) {
            for(int b = 0; b < m; b++) {
                if(cells[a][b].visited) {
                    continue;
                }
                q.offerLast(cells[a][b]);
                System.out.println(cells[a][b].x + " " + cells[a][b].y);
                while(q.peekFirst() != null) {
                    int i = q.peekFirst().x;
                    int j = q.peekFirst().y;
                    if(i != n-1 && !cells[i+1][j].visited) {
                        q.offerLast(cells[i+1][j]);
                        cells[i+1][j].visited = true;
                    }
                    if(i != 0  && !cells[i-1][j].visited) {
                        q.offerLast(cells[i-1][j]);
                        cells[i-1][j].visited = true;
                    }
                    if(j != m-1 && !cells[i][j+1].visited) {
                        q.offerLast(cells[i][j+1]);
                        cells[i][j+1].visited = true;
                    }
                    if(j != 0 && !cells[i][j-1].visited) {
                        q.offerLast(cells[i][j-1]);
                        cells[i][j-1].visited = true;
                    }
                    q.pollFirst();
                }
                count++;
            }
        }
        return count;
    }
}