import java.io.*;
import java.util.StringTokenizer;
public class Photoshoot {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        String s = br.readLine();
        String b = s;
        int [] prefix = new int [n];
        int count = 0;
        for(int i = 0; i < n; i++) {
            if((i %2 == 1 && s.charAt(i) == 'G')) {
                count--;
            } else if(i %2 == 0 && s.charAt(i) == 'G') {
                count++;
            }
            prefix[i] = count;
            //System.out.print(prefix[i] + " ");
        }
        int max = prefix[1];
        int a = 0;
        for(int i = 1; i <= n-2; i+=2) {
            if(prefix[i] > max) {
                a = i;
                //System.out.println("prefix is: " + prefix[i] + " and max is: " + max);
                max = prefix[i];
            }  
        }
        
        System.out.println(reversed(b, a));
        //System.out.println(a);
    }

    public static String reversed(String s, int a) {
        String ret = "";
        for(int i = a; i >= 0; i--) {
            ret += s.charAt(i);
        }
        ret += s.substring(a+1);
        return ret;
    }
}

// 


// Output: GHGGGGHHGHHHGHG
// Expected: HGHGGGHGHHHGHG

// output2: HGHGGGHGHHHGHG