import java.io.*;
import java.util.*;
public class PairedUp {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        // BufferedReader br = new BufferedReader(new FileReader("pairup.in"));
        // PrintWriter pw = new PrintWriter(new FileWriter("pairup.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int [][] arr = new int [n][2];
        
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i][0] = Integer.parseInt(st.nextToken());
            arr[i][1] = Integer.parseInt(st.nextToken());
        }
        



        
        pw.println();
        br.close();
        pw.close();
    }
}
