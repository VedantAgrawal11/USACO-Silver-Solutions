import java.io.*;
import java.util.*;
public class BuildingRoads {
    public static void main(String [] args) throws IOException {
        FastIO io = new FastIO();
        
        int n = io.nextInt();
        int m = io.nextInt();

        int [][] arr = new int[m][2];
        Map<Integer, City> hm = new HashMap<>();

        for(int i = 0; i < m; i++) {
            arr[i][0] = io.nextInt();
            arr[i][1] = io.nextInt();
        }

        for(int i = 1; i <= n; i++) {
            hm.put(i, new City(i, new ArrayList<Integer>(), false));
            // System.out.println("adding i: " + i);
        }

        for(int i = 0; i < m; i++) {
            // System.out.println("reading: " + i);
            hm.get(arr[i][0]).roads.add(arr[i][1]);
            hm.get(arr[i][1]).roads.add(arr[i][0]);
        }


        Queue<Integer> q = new ArrayDeque<>();
        List<Integer> ret = new ArrayList<>();
        for(int i = 1; i <= n; i++) {
            if(hm.get(i).visited == true) continue;
            q.add(i);
            ret.add(i);
            hm.get(i).visited = true;
            while(!q.isEmpty()) {
                int a = q.poll();
                for(int x : hm.get(a).roads) {
                    if(hm.get(x).visited == false) q.add(x);
                    hm.get(x).visited = true;
                }
            }
        }
        
        io.println(ret.size()-1);
        for(int i = 1; i < ret.size(); i++) {
            io.println(ret.get(0) + " " + ret.get(i));
        }

        io.close();
    }
}
class City {
    public int num;
    public List<Integer> roads;
    public boolean visited;
    
    public City(int n, List<Integer> r, boolean v) {
        num = n;
        roads = r;
        visited = v;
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