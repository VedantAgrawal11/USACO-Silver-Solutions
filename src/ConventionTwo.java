import java.io.*;
import java.util.*;
public class ConventionTwo {
    public static void main(String [] args) throws IOException {
        
        // BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        // PrintWriter pw = new PrintWriter(System.out);

        BufferedReader br = new BufferedReader(new FileReader("convention2.in"));
        PrintWriter pw = new PrintWriter(new FileWriter("convention2.out"));


        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        Cow [] arr = new Cow[n];
        for(int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());

            arr[i] = new Cow(a, i, b);
        }

        Arrays.sort(arr);
        
        PriorityQueue<Cow> pq = new PriorityQueue<>(Cow.BY_SENIORITY);

        int delay = 0;
        int max = 0;
        int i = 1;
        Cow pivot = arr[0];
        boolean bool = true;
        while(i < n || !pq.isEmpty()) {
            int t = pivot.departure + delay;
            
            if(i < n && (arr[i].arrival <= t)) {
                pq.add(arr[i]);
                i++;
            } else {
                if(pq.isEmpty()) {
                
                    pivot = arr[i];
                    delay = 0;
                    bool = false;
                    i++;
                    continue;
                }
                
                pivot = pq.poll();
                
                max = Math.max(max, t-pivot.arrival);
                delay = t-pivot.arrival;
            }
        }

        pw.println(max);
        pw.close();
    }

} 
class Cow implements Comparable<Cow> {
    public int arrival;
    public int ind;
    public int time;
    public int departure;
    public Cow(int arrival, int ind, int time) {
        this.arrival = arrival;
        this.ind = ind;
        this.time = time;
        departure = this.time + this.arrival;
    }

    @Override
    public int compareTo(Cow a) {
       return this.arrival - a.arrival; 
    }

    @Override
    public String toString() {
        return this.arrival + " " + this.time;
    }
    static final Comparator<Cow> BY_SENIORITY = Comparator.comparingInt(r -> r.ind);
}