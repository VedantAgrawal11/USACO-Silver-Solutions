import java.io.*;
import java.util.Scanner;
public class BreedCounting {
    public static void main(String[] args) throws IOException {
//    Scanner scanner = new Scanner(System.in);
      Scanner scanner = new Scanner(new File("bcount.in"));
      PrintWriter out = new PrintWriter( new FileWriter("bcount.out"));
        int n = scanner.nextInt();
        int q =  scanner.nextInt();
        int [] breedIds = new int[n];
        int [][] prefix = new int[n][3];
        int h = 0;
        int g = 0;
        int j = 0;
        for(int i = 0; i < n; i++){
            breedIds[i] = scanner.nextInt();
            if(breedIds[i] == 1) {
                h++;
            } else if(breedIds[i] == 2) {
                g++;
            } else {
                j++;
            }
            prefix[i][0] = h;
            prefix[i][1] = g;
            prefix[i][2] = j;
        }
        int[][] queries = new int[q][2];
        for(int i = 0; i < q; i++){
            int a = scanner.nextInt()-1;
            int b = scanner.nextInt()-1;
            int holsteins;
            int guernseys;
            int jerseys;
            if(a == 0) {
                holsteins = prefix[b][0];
                guernseys = prefix[b][1];
                jerseys = prefix[b][2];
            } else {
                holsteins = prefix[b][0]-prefix[a-1][0];
                guernseys = prefix[b][1] - prefix[a-1][1];
                jerseys = prefix[b][2] - prefix[a-1][2];
            }
            out.println(holsteins + " " + guernseys + " " + jerseys);

        }
        out.close();
    }
}
