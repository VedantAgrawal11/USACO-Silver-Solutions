import java.util.*;
import java.io.*;
public class RestaurantCustomers {
    public static void main(String [] args) throws IOException {
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // StringTokenizer st = new StringTokenizer(br.readLine());
        FastIO io = new FastIO();
        PrintWriter pw = new PrintWriter(System.out);
        
        // int n = Integer.parseInt(st.nextToken());
        int n = io.nextInt();
        Customer [] arr = new Customer [n];
        for(int i = 0; i < n; i++) {
            int a = io.nextInt();
            int b = io.nextInt();
            // st = new StringTokenizer(br.readLine());
            // int a = Integer.parseInt(st.nextToken());
            // int b = Integer.parseInt(st.nextToken());
            arr[i] = new Customer(a, b);
        } 

        Arrays.sort(arr, Customer.BY_ARRIVAL);
        PriorityQueue<Customer> pq = new PriorityQueue<>(Customer.BY_DEPARTURE);
        pq.add(arr[0]);
        int maxPeople = 1;
        for(int i = 1; i < n; i++) {
            Customer cur = arr[i];
            while(!pq.isEmpty() && cur.arrival > pq.peek().departure) {
                pq.poll();
            }
            pq.add(cur);
            maxPeople = Math.max(maxPeople, pq.size());
        }

        pw.println(maxPeople);

        pw.close();
        io.close();
        // br.close();

    }
}

class Customer implements Comparable<Customer> {
        public int arrival;
        public int departure; 
        public Customer(int arrival, int departure) {
            this.arrival = arrival;
            this.departure = departure;
        }

        public int compareTo(Customer other) {
            return this.arrival - other.arrival;
        }

        static final Comparator<Customer> BY_ARRIVAL = Comparator.comparingInt(r -> r.arrival);
        static final Comparator<Customer> BY_DEPARTURE = Comparator.comparingInt(r -> r.departure);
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