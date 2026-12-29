import java.io.*;
import java.util.Arrays;
import java.util.StringTokenizer;
public class LemonadeLine {
    public static void main(String[] args) throws IOException, FileNotFoundException {
        BufferedReader br = new BufferedReader(new FileReader("lemonade.in"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        PrintWriter pw = new PrintWriter(new FileWriter("lemonade.out"));
        
        int n = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int [] arr = new int [n];
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(arr);
        int count = 0;
        for(int i = n-1; i >= 0; i--) {
            if(arr[i] >= count) {
                count++;
            } else {
                break;
            }
        }
        pw.println(count);
        pw.close();


    }

}