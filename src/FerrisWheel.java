import java.util.*;
import java.io.*;
public class FerrisWheel {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        PrintWriter pw = new PrintWriter(System.out);

        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        int [] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);
        int l = 0; 
        int r = arr.length-1;
        int count = 0;
        int total = 0;
        while(l <= r) {
            if(arr[r] + arr[l] > x) {
                r--;
                count++;
            } else {
                r--;
                l++;
                count++;
            }
        }
        pw.println(count);
        pw.close();
    }
}
