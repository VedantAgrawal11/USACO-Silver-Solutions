import java.io.*;
import java.util.StringTokenizer;

public class HoofPaperScissors {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("hps.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("hps.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());

        char [] arr = new char[n];
        int h = 0;
        int p = 0;
        int s = 0;

        int [][] prefix = new int[n][3];
        int [][] suffix = new int[n][3];

        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());
            arr[i] = st.nextToken().charAt(0);

            if(arr[i] == 'H') h++;
            else if (arr[i] == 'P') p++;
            else s++;

            prefix[i][0] = h;
            prefix[i][1] = p;
            prefix[i][2] = s;
        }
        
        h = 0;
        p = 0;
        s = 0;
        for(int i = n-1; i >= 0; i--) {
            if(arr[i] == 'H') h++;
            else if (arr[i] == 'P') p++;
            else s++;

            suffix[i][0] = h;
            suffix[i][1] = p;
            suffix[i][2] = s;
        }
        int max = 0;
        
        for(int i = 0; i < n; i++) {
            int x = Math.max(prefix[i][0], prefix[i][1]);
            x = Math.max(x, prefix[i][2]);

            if(i == n-1) {
                max = Math.max(max, x);
                break;
            }

            int y = Math.max(suffix[i+1][0], suffix[i+1][1]);
            y = Math.max(y, suffix[i+1][2]);

            max = Math.max(max, x + y);
            // System.out.printf("If split at %d, wins would be: %d\n", i, x+y);

        }
        
        pw.println(max);
        pw.close();
    }
}