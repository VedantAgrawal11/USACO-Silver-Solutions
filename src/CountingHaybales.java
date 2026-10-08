import java.io.*;
import java.util.*;
public class CountingHaybales {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter pw = new PrintWriter(System.out);
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());

        int [] arr = new int[n];

        for(int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);


        for(int i = 0; i < q; i++) {
            st = new StringTokenizer(br.readLine());
            int r = Integer.parseInt(st.nextToken());
            int l = Integer.parseInt(st.nextToken());

            int right = findIndex(arr, r);
            int left = findIndex(arr, l);
            if(right < left) pw.println("range is: " + r + " " + l + " and right and left are: " + right + " " + left);
            pw.println(right - left + 1);
        }
        pw.close();
        br.close();

    }
    
    public static int findIndex(int [] arr, int target) {
        int l = 0;
        int r = arr.length-1;
        while(l <= r) {
            int mid = (l+r)/2;
            if(arr[mid] == target) {
                return mid;
            } else if(arr[mid] > target) {
                r = mid-1;
            } else {
                l = mid+1;
            }
            if(r - l <= 1) {
                if(arr[r] != target && arr[l] != target) {
                    if(target < arr[r]) {
                        return l;
                    } else {
                        return r;
                    }
                }
            }
        }
        return -1;
    }
}
