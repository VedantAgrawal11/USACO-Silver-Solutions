import java.io.*;
import java.util.*;
public class SumOfThreeValues {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());
        int [] arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int a = -1;
        int b = 0;
        int c = 0;
        Map<Integer, Integer> hm = new HashMap<>();
        for(int i = 0; i < n; i++) {
            int cur = arr[i];
            int target = x - cur;
            for(int j = i+1; j < n; j++) {
                if(hm.containsKey(target-arr[j])) {
                    a = i+1;
                    b = hm.get(target-arr[j])+1;
                    c = j+1;
                    // System.out.println(arr[a] + " " + arr[b] + " " + arr[c]);
                    break;
                } else {
                    hm.put(arr[j], j);
                }
            }
            if(a != -1) {
                break;
            }
        }
        if(a != -1) {
            System.out.println(a + " " + b + " " + c);
        } else {
            System.out.println("IMPOSSIBLE");
        }
        br.close();
    }
}
