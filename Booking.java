public class Booking {
    int id;
    String user;
    int row;
    int startPlace;
    int count;
    long expiresAt;

    public Booking(int id, String user, int row, int startPlace, int count, long expiresAt) {
        this.id = id;
        this.user = user;
        this.row = row;
        this.startPlace = startPlace;
        this.count = count;
        this.expiresAt = expiresAt;
    }

    public String toString() {
        return "бронь #" + id + " (" + user + ", ряд " + (row + 1) + ", места "
                + (startPlace + 1) + "-" + (startPlace + count) + ")";
    }
}
