import java.util.*;
import java.io.*;
public class QuietHourAlarm {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        PrintWriter pw = new PrintWriter(System.out);
        
        int t = Integer.parseInt(st.nextToken());

        for(int x = 0; x < t; x++) {
            st = new StringTokenizer(br.readLine());
            
            int a = Integer.parseInt(st.nextToken());
            int d = Integer.parseInt(st.nextToken());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());
            int k = Integer.parseInt(st.nextToken());
            int time = a;
    
            if(time > r) {
                time += (k-1)*d;
                pw.println(time);
                continue;
            } else if(time >= l && time <= r) {
                time = r + 1;
                time = (k-1)*d + time;
                pw.println(time);
                continue;
            }
            while(k > 0) {
                // if(time >= l && time <= r) {
                //     time = r+1;
                //     k--;
                // } else {
                //     k--;
                //     time += d;
                // }     
                k--;
                time += d;
                if(time >= l && time <= r) time = r+1; 
            }


            pw.println(time);
        }

        pw.close();

    }    
}
