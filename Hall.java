import java.util.HashSet;
import java.util.Set;
 
public class Hall {
    private int rows;
    private int places;
    private Seat[][] seats;
    private int nextId = 1;
 
    public Hall(int rows, int places) {
        this.rows = rows;
        this.places = places;
        seats = new Seat[rows][places];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < places; j++) {
                seats[i][j] = new Seat();
            }
        }
    }
 
    public int getRows() { return rows; }
    public int getPlaces() { return places; }
 
    public synchronized Booking reserve(String user, int row, int startPlace, int count, long holdMs) {
        if (row < 0 || row >= rows || startPlace < 0 || count <= 0 || startPlace + count > places) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            if (seats[row][startPlace + i].status != Seat.FREE) {
                return null;
            }
        }
        long until = System.currentTimeMillis() + holdMs;
        Booking b = new Booking(nextId++, user, row, startPlace, count, until);
        for (int i = 0; i < count; i++) {
            Seat s = seats[row][startPlace + i];
            s.status = Seat.RESERVED;
            s.bookingId = b.id;
            s.reservedUntil = until;
        }
        return b;
    }
 
    public synchronized boolean confirm(Booking b) {
        for (int i = 0; i < b.count; i++) {
            Seat s = seats[b.row][b.startPlace + i];
            if (s.status != Seat.RESERVED || s.bookingId != b.id) {
                return false;
            }
        }
        for (int i = 0; i < b.count; i++) {
            seats[b.row][b.startPlace + i].status = Seat.SOLD;
        }
        return true;
    }
 
    public synchronized int releaseExpired() {
        long now = System.currentTimeMillis();
        Set<Integer> ids = new HashSet<Integer>();
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < places; j++) {
                Seat s = seats[i][j];
                if (s.status == Seat.RESERVED && now > s.reservedUntil) {
                    ids.add(s.bookingId);
                    s.status = Seat.FREE;
                    s.bookingId = -1;
                }
            }
        }
        return ids.size();
    }
 
    public synchronized int countSold() {
        int c = 0;
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < places; j++)
                if (seats[i][j].status == Seat.SOLD) c++;
        return c;
    }
 
    public synchronized void print() {
        System.out.print("    ");
        for (int j = 0; j < places; j++) System.out.print((j + 1) + " ");
        System.out.println();
        for (int i = 0; i < rows; i++) {
            System.out.print("р" + (i + 1) + "  ");
            for (int j = 0; j < places; j++) {
                int st = seats[i][j].status;
                char c = '.';
                if (st == Seat.RESERVED) c = 'R';
                if (st == Seat.SOLD) c = 'X';
                System.out.print(c + " ");
            }
            System.out.println();
        }
    }
}
 
