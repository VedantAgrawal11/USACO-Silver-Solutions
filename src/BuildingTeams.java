import java.io.*;
import java.util.*;
public class BuildingTeams {
    public static void main(String [] args) throws IOException {
        FastIO io = new FastIO();
        int n = io.nextInt();
        int m = io.nextInt();

        Map<Integer, Pupil> hm = new HashMap<>();
        
        for(int i = 1; i <= n; i++) {
            hm.put(i, new Pupil(i));
        }

        for(int i = 0; i < m; i++) {
            int a = io.nextInt();
            int b = io.nextInt();
            hm.get(a).friends.add(b);
            hm.get(b).friends.add(a);
        }

        for(int i = 1; i <= n; i++) {
            if(hm.get(i).team != 0) continue;
            hm.get(i).team = 1;
            Queue<Integer> q = new ArrayDeque<>();
            q.add(i);    
            while(!q.isEmpty()) {
                int a = q.poll();
                for(int x : hm.get(a).friends) {
                    if(hm.get(x).team != 0) {
                        if(hm.get(a).team == hm.get(x).team) {
                            io.println("IMPOSSIBLE");
                            io.close();
                            return;
                        }
                        continue;
                    }
                    q.add(x);
                    if(hm.get(a).team == 1) hm.get(x).team = 2;
                    else hm.get(x).team = 1;
                }
            }
        }

        for(int i = 1; i <= n; i++) {
            if(hm.get(i).team == 0) {
                hm.get(i).team = 1;
            }
            if(i != n) io.print(hm.get(i).team + " ");
            else io.print(hm.get(i).team);
        }
        io.close();
    }
}
class Pupil {
    public int num;
    public int team;
    public List<Integer> friends;
    public Pupil(int n) {
        num = n;
        team = 0;
        friends = new ArrayList<>();
    }
}   
class FastIO extends PrintWriter {
    private InputStream stream;
    private byte[] buf = new byte[1 << 16];
    private int curChar, numChars;

    // standard input
    public FastIO() { this(System.in, System.out); }
    public FastIO(InputStream i, OutputStream o) {
        super(o);
        stream = i;
    }
    // file input
    public FastIO(String i, String o) throws IOException {
        super(new FileWriter(o));
        stream = new FileInputStream(i);
    }

    // throws InputMismatchException() if previously detected end of file
    private int nextByte() {
        if (numChars == -1) throw new InputMismatchException();
        if (curChar >= numChars) {
            curChar = 0;
            try {
                numChars = stream.read(buf);
            } catch (IOException e) { throw new InputMismatchException(); }
            if (numChars == -1) return -1;  // end of file
        }
        return buf[curChar++];
    }

    // to read in entire lines, replace c <= ' '
    // with a function that checks whether c is a line break
    public String next() {
        int c;
        do { c = nextByte(); } while (c <= ' ');
        StringBuilder res = new StringBuilder();
        do {
            res.appendCodePoint(c);
            c = nextByte();
        } while (c > ' ');
        return res.toString();
    }
    public int nextInt() {  // nextLong() would be implemented similarly
        int c;
        do { c = nextByte(); } while (c <= ' ');
        int sgn = 1;
        if (c == '-') {
            sgn = -1;
            c = nextByte();
        }
        int res = 0;
        do {
            if (c < '0' || c > '9') throw new InputMismatchException();
            res = 10 * res + c - '0';
            c = nextByte();
        } while (c > ' ');
        return res * sgn;
    }
    public double nextDouble() { return Double.parseDouble(next()); }
}