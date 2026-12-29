import java.io.*;
import java.util.StringTokenizer;
public class FractionAndSix {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());
        for(int x = 0; x < t; x++) {
            int [] a = new int[26];
            int [] b = new int[26];
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());
            String c = br.readLine();
            String d = br.readLine();
            if(m > n) {
                System.out.println("No");
                continue;
            }
            // 97 = a 
            
            for(int i = 0; i < n; i++) {
                a[c.charAt(i)-97]++;
            }
            for(int i = 0; i < m; i++) {
                b[d.charAt(i)-97]++;
            }
            boolean bool = true;
            for(int i = 0; i < a.length; i++) {
                if (i == 115-97 || i == 8 || i == 23) {
                    if(a[i] - b[i] != 1) {
                        System.out.println("no");
                        bool = false;
                        break;
                    }
                } else if(a[i] - b[i] != 0) {
                    bool = false;
                    System.out.println("no");
                    break;
                }
                
            }
            if(bool) System.out.println("yes");
        }

    }

}
