import java.io.*;
import java.util.Arrays;
import java.util.Comparator;
import java.util.StringTokenizer;
public class MovieFestival {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        long [][] arr = new long [n][2];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Long.parseLong(st.nextToken());
            arr[i][1] = Long.parseLong(st.nextToken());
        }

        Arrays.sort(arr, Comparator.comparingLong(row -> row[1]));

        int num = 1;
        long lastEnd = arr[0][1];

        for(int i = 0; i < n-1; i++) {
            if(lastEnd <= arr[i+1][0]) {
                num++;
                lastEnd = arr[i+1][1];
            }
        }
        
        // if(lastEnd <= arr[n-1][0]) num++;
        System.out.println(num);

    }
}