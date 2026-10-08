import java.io.*;
import java.util.StringTokenizer;
public class ForestQueries {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        char [][] arr = new char[n][n];
        int [][] prefix = new int [n][n];
        int count = 0;
        for(int i = 0; i < n; i++) {
            String s = br.readLine();
            for(int j = 0; j < n; j++) {
                arr[i][j] = s.charAt(j);
                if(arr[i][j] == '*') {
                    count++;
                }
                prefix[i][j] = count;
            }
            count = 0;
        }

        for(int i = 0; i < q; i++) {
            st = new StringTokenizer(br.readLine());
            int y1 = Integer.parseInt(st.nextToken());
            int y2 = Integer.parseInt(st.nextToken());
            int x1 = Integer.parseInt(st.nextToken());
            int x2 = Integer.parseInt(st.nextToken());

            int total;
            // y2x2 - y2(x1-1) + y1x2 - y1(x1-1)
            if(x1 != 1 && x2 != 1) {
                total = prefix[y2][x2] - prefix[y2][x1-1];
            }
        }


    }
}
