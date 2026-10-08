import java.io.*;
import java.util.StringTokenizer;
public class GoodSubarrays {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());
        for(int a = 0; a < t; a++) {
            int n = Integer.parseInt(br.readLine());
            int [] prefix = new int[n];
            int [] arr = new int [n];
            String line = br.readLine();
            for(int i = 0; i < n; i++) {
                arr[i] = line.charAt(i) - '0';
                if(i != 0) {
                    prefix[i] = prefix[i-1] + arr[i];
                } else {
                    prefix[i] = arr[0];
                }
            }
            System.out.println();
            int count = 0;
            for(int i = 0; i < n; i++) {
                for(int j = i+1; j < n; j++) {
                    if(i != 0 && j-i + 1 == prefix[j] - prefix[i-1]) {
                        count++;
                        System.out.println(i + " " + j + " " + prefix[i-1] + " " + prefix[j]);
                    } else if (i == 0 && j+1 == prefix[j]) {
                        count++;
                        System.out.println(i + " " + j + " " + prefix[j]);
                    }

                }
            }
            System.out.println(count);            
        }
    }
}    
