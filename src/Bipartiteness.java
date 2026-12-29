/* 
1. Sort it into 2 different groups of size x and y
2. print out result based on this formula: x*y + 1 - n
*/
import java.io.*;
import java.util.*;
public class Bipartiteness {
    public static void main(String [] args) throws IOException {
        FastIO io = new FastIO();
        int n = io.nextInt();

        BipartiteNode [] arr = new BipartiteNode[n+1];

        for(int i = 1; i <= n; i++) {
            arr[i] = new BipartiteNode(i);
        }

        for(int i = 0; i < n-1; i++) {
            int a = io.nextInt();
            int b = io.nextInt();
            
            arr[a].edges.add(arr[b]);
            arr[b].edges.add(arr[a]);
        }

        
        
        for(int i = 1; i <= n; i++) {
            if(arr[i].visited == true) continue;
            Queue<BipartiteNode> q = new ArrayDeque<>();
            q.add(arr[i]);
            arr[i].first = true;
            arr[i].visited = true;

            while(!q.isEmpty()) {
                BipartiteNode bn = q.poll();
                for(BipartiteNode a : bn.edges) {
                    if(a.visited == true) continue;
                    q.add(a);
                    a.first = !bn.first;
                    a.visited = true;
            
                }
            
            }
        }
        long x = 0;
        long y = 0;

        for(int i = 1; i <= n; i++) {
            if(arr[i].first) x++;
            else y++;
        }

        io.println(x*y + 1 - n);
        io.close();
    }
}

class BipartiteNode {
    public int num;
    public List<BipartiteNode> edges;
    public boolean first;
    public boolean visited;
    BipartiteNode(int n) {
        num = n;
        edges = new ArrayList<>();
        first = false;
        visited = false;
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