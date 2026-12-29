import java.io.*;
import java.util.*;
public class CountingHaybales {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br = new BufferedReader(new FileReader("haybales.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("haybales.out"));
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());

        int [] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        
        Arrays.sort(arr);
        //System.out.println();
        // System.out.println(findIndex(0,arr, false) + " " + findIndex(10,arr, true));
        for(int i = 0; i < q; i++) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            int x = findIndex(a, arr, false);
            int y = findIndex(b, arr, true);
            // System.out.println("a and b: " + a + " " + b);
            // System.out.println("y and x: " + y + " " + x);
            if(x == -1 && y == -1) pw.println(0);
            else if(x == arr.length + 1 && y == arr.length + 1) pw.println(0);
            else if(x == -1 && y == arr.length + 1) pw.println(arr.length);
            else { 
                x = Math.max(x, 0);
                y = Math.min(y, arr.length-1);
                pw.println(y-x + 1);
            }
        }
        pw.close();
        br.close();
    }

    public static int findIndex(int target, int [] arr, boolean upper) {
        int l = 0; 
        int r = arr.length-1;
        int ret = -1;
        int mid = -1;
        if(arr[0] > target ) return -1;
        if(arr[arr.length-1] < target) return arr.length + 1;
        while(l <= r) {
            mid = (r-l)/2 + l;
            if(arr[mid] < target) {
                l = mid;
            } else if(arr[mid] > target) {
                r = mid;
            } else {
                return mid;
            }
            if(r-l == 1) {
                if(upper) {
                    if(arr[r] == target) return r;
                    return l;
                }      
                if(arr[l] == target) return l;
                return r;  
            }
        }
        return ret;
    }
}
