import java.util.Scanner;
public class StaticRangeSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int q = scanner.nextInt();
        int [] arr = new int [n];
        for(int i = 0; i < n; i++) {
            arr[i] = scanner.nextInt();
        }
        for (int i = 0; i < q; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            int sum = 0;
            for(int j = a; j<b; j++) {
                sum += arr[j];
            }
            System.out.println(sum);
        }
    }
}