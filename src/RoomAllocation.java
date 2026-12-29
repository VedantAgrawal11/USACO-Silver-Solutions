import java.util.*;
import java.io.*;
public class RoomAllocation {
    public static void main(String [] args) throws IOException {
        FastIO io = new FastIO();
        
        int n = io.nextInt();
        Room [] rooms = new Room[n];

        
        for(int i = 0; i < n; i++) {
            int arr = io.nextInt();
            int dep = io.nextInt();
            rooms[i] = new Room(arr, dep);
            rooms[i].origInd = i;
        }

        Arrays.sort(rooms, Room.BY_ARRIVAL);
        PriorityQueue<Room> pq = new PriorityQueue<>(Room.BY_DEPARTURE);

        rooms[0].roomNum = 1;
        pq.add(rooms[0]);

        long roomNum = 1;

        
        long [] path = new long[n];
        path[rooms[0].origInd] = roomNum;
        

        for(int i = 1; i < n; i++) {
            if(rooms[i].arrival > pq.peek().departure) {
                Room room = pq.poll();
                rooms[i].roomNum = room.roomNum;
                pq.add(rooms[i]);

                path[rooms[i].origInd] = rooms[i].roomNum;
            } else {
                roomNum++;

                rooms[i].roomNum = roomNum;
                pq.add(rooms[i]);

                path[rooms[i].origInd] = roomNum;
            }
        }

        io.println(pq.size());
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < n; i++) {
            if(i == path.length - 1) sb.append(path[i]);
            else sb.append(path[i] + " ");
        }

        io.println(sb);
        io.close();
    }
}
class Room {
    public long arrival;
    public long departure;
    public long roomNum;
    public int origInd;
    public Room(long arr, long dep, long room, int ind) {
        this.arrival = arr;
        this.departure = dep;
        this.roomNum = room;
        this.origInd = ind;
    }

    public Room(long arr, long dep) {
        this.arrival = arr;
        this.departure = dep;
    }

    static final Comparator<Room> BY_ARRIVAL = Comparator.comparingLong(r -> r.arrival);
    static final Comparator<Room> BY_DEPARTURE = Comparator.comparingLong(r -> r.departure);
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