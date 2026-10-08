import java.io.*;
import java.util.*;
public class CellularNetwork {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        int [] cit = new int[n];
        int [] tow = new int[m];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            cit[i] = Integer.parseInt(st.nextToken());
        }


        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < m; i++) {
            tow[i] = Integer.parseInt(st.nextToken());
        }
        int a = 0;
        int max = 0;
        // a is the pointer for which tower should be used for the ith city
        for(int i = 0; i < n; i++) {
            while(a < m-1 && tow[a] < cit[i]) {
                a++;
                // Finds the suitable a that gives you 2 towers closest to the ith city. 
                // This works because it is sandwiching the city between the two towers: one just after it and the other just before it. 
                // The second that it finds a tower past the ith city, it stops, allowing you to compare
            }
            int left;
            if(a > 0) {
                left = Math.abs(tow[a-1] - cit[i]);
            } else {
                left = Integer.MAX_VALUE;
            }
            
            int right = Math.abs(tow[a] - cit[i]);
            int min = Math.min(left, right); // find which tower is closest to ith city
            max = Math.max(min, max);
        }
        System.out.println(max);
    }
}