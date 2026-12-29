import java.io.*;
import java.util.StringTokenizer;
public class StakesAndShapes {
    public static void main(String [] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int t = Integer.parseInt(st.nextToken());
        for(int k = 0; k < t; k++) {
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            int z = Integer.parseInt(st.nextToken());
            int n = x + y + z; // rock, scissors, paper
            String ret = "";
            for(int i = 0; i < n; i++) {
                if(x >= y && x >= z) {
                    x--;
                    ret += "P";
                } else if(y >= z && y >= x) {
                    y--;
                    ret += "R";
                } else {
                    z--;
                    ret += "S";
                }
            }
            System.out.println(ret);
        }
    }
        
}