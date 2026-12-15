public class Seat {
    public static final int FREE = 0; 
    public static final int RESERVED = 1;
    public static final int SOLD = 2; 

    int status = FREE;
    int bookingId = -1;
    long reservedUntil = 0;
}
