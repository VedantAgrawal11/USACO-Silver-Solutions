import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;
public class Apartments {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int [] x = new int[n];
        int [] y = new int[m];
        for(int i = 0; i < n; i++) {
            x[i] = Integer.parseInt(st.nextToken());
        }
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++) {
            y[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(x);
        Arrays.sort(y);
        int a = 0;
        int b = 0;
        int count = 0;
        while(a < n && b < m) {
            //System.out.println(a + " " + b);
            if(Math.abs(x[a] - y[b]) <= k) {
                //System.out.println(y[a]+ " " + x[b]);
                a++;
                b++;
                count++;
            } else if(x[a] < y[b]) {
                a++;
            } else {
                b++;
            }    
        }
        System.out.println(count);
    }

}