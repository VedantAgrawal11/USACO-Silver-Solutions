import java.io.*;
import java.util.StringTokenizer;

public class BreedCounting {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("bcount.in"));
        PrintWriter out = new PrintWriter(new FileWriter("bcount.out"));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());
        int[] breedIds = new int[n];
        int[][] prefix = new int[n][3];
        int h = 0;
        int g = 0;
        int j = 0;

        for (int i = 0; i < n; ++i) {
            breedIds[i] = Integer.parseInt(br.readLine());
            if (breedIds[i] == 1) {
                ++h;
            } else if (breedIds[i] == 2) {
                ++g;
            } else {
                ++j;
            }
            prefix[i][0] = h;
            prefix[i][1] = g;
            prefix[i][2] = j;
        }

        for (int i = 0; i < q; ++i) {
            StringTokenizer stQuery = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(stQuery.nextToken()) - 1;
            int b = Integer.parseInt(stQuery.nextToken()) - 1;
            int holsteins;
            int guernseys;
            int jerseys;
            if (a == 0) {
                holsteins = prefix[b][0];
                guernseys = prefix[b][1];
                jerseys = prefix[b][2];
            } else {
                holsteins = prefix[b][0] - prefix[a - 1][0];
                guernseys = prefix[b][1] - prefix[a - 1][1];
                jerseys = prefix[b][2] - prefix[a - 1][2];
            }

            out.println(holsteins + " " + guernseys + " " + jerseys);
        }

        out.close();
        br.close();
    }
}
