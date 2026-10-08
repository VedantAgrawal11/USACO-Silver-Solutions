import java.util.Scanner;
public class Books {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int t = scanner.nextInt();
        int [] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        scanner.close();
        int sum = arr[0];
        int maxCount = 0;
        int l = 0;
        int r = 0;
        
        while(r < n-1) {
            if(sum < t) {
                r++;
                sum += arr[r];
            } else {
                sum -= arr[l];
                l++;
            }
            if(sum <= t) {
                int count = r-l + 1;
                maxCount = Math.max(count,maxCount);
            }
            
        }
        if(arr.length == 1) {
            if(arr[0] < t) {
                System.out.println(1);
            } else {
                System.out.println(0);
            }
        } else {
            System.out.println(maxCount); 
        }
    }
}
