import java.io.*;
import java.util.StringTokenizer;

public class BreedCounting {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("bcount.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("bcount.out"));
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());
       
        long h = 0;
        long g = 0;
        long j = 0;
        long [][] prefix = new long[n+1][3];
        for(int i = 1; i  <= n; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            if(a == 1) h++;
            else if(a == 2) g++;
            else j++;
            prefix[i][0] = h;
            prefix[i][1] = g;
            prefix[i][2] = j;
        }

        for(int i = 0; i < q; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            h = prefix[b][0] - prefix[a-1][0];
            g = prefix[b][1] - prefix[a-1][1];
            j = prefix[b][2] - prefix[a-1][2];

            pw.println(h + " " + g + " " + j);
        }


        pw.close();
    }
}
