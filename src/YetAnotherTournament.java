import java.util.StringTokenizer;
import java.util.Arrays;
import java.io.*;
public class YetAnotherTournament {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());

        for(int x = 0; x < t; x++) {
            st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            int m = Integer.parseInt(st.nextToken());

            st = new StringTokenizer(br.readLine());


            int [] arr = new int[n];
            for(int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(arr);
            int wins = 0;
            for(int i = 0; i < n; i++) {
                if(m >= arr[i]) {
                    m -= arr[i];
                    wins++;
                } else {
                    i = n;
                }
            }
            if(wins > n-1) { 
                System.out.println(1);
            } else {
                if(arr[wins] > wins) {
                    System.out.println(n-wins-1);
                } else {
                    System.out.println(n-wins);
                }
            }



        }
    }

}