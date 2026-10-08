import java.io.*;
import java.util.HashSet;
import java.util.Set;
public class LongestSublists {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int n = Integer.parseInt(br.readLine());
        int k = Integer.parseInt(br.readLine());
        

        int [] arr = new int[n];
        
        for(int i = 1; i <= n; i++) {
            arr[i-1] = (i*i*i - (i)*(i))%k;
            System.out.print(arr[i-1] + " ");
        }
        Set<Integer> set = new HashSet<>();
        int a = 0;
        int b = 0;
        int maxCount = 0;
        int count = 0;
        while(b < n) {
            if(set.contains(arr[b])) {
                set.remove(arr[a]);
                a++;
                count--;
            } else {
                set.add(arr[b]);
                b++;
                count++;
            }
            maxCount = Math.max(maxCount, count);
        }
        System.out.println(maxCount);
    }
}
