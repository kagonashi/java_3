import java.util.Random;
 
public class User extends Thread {
    private String name;
    private Hall hall;
    private Statistics stats;
    private long holdMs;
    private int tries;
    private Random rnd = new Random();
 
    public User(String name, Hall hall, Statistics stats, long holdMs, int tries) {
        this.name = name;
        this.hall = hall;
        this.stats = stats;
        this.holdMs = holdMs;
        this.tries = tries;
    }
 
    public void run() {
        for (int t = 0; t < tries; t++) {
            int row = rnd.nextInt(hall.getRows());
            int count = 1 + rnd.nextInt(3);
            int start = rnd.nextInt(hall.getPlaces());
 
            stats.attempts.incrementAndGet();
            Booking b = hall.reserve(name, row, start, count, holdMs);
 
            if (b == null) {
                stats.failed.incrementAndGet();
                System.out.println(name + ": не удалось забронировать " + count + " мест в ряду " + (row + 1));
            } else {
                stats.reserved.incrementAndGet();
                System.out.println(name + ": создана " + b);
 
                if (rnd.nextInt(100) < 70) {
                    sleepMs(200 + rnd.nextInt(1300));
                    if (hall.confirm(b)) {
                        stats.paid.incrementAndGet();
                        stats.ticketsSold.addAndGet(b.count);
                        System.out.println(name + ": оплачена " + b);
                    } else {
                        stats.latePayment.incrementAndGet();
                        System.out.println(name + ": оплата не прошла, бронь #" + b.id + " уже отменена");
                    }
                } else {
                    System.out.println(name + ": не стал платить за бронь #" + b.id);
                }
            }
            sleepMs(100 + rnd.nextInt(300));
        }
    }
 
    private void sleepMs(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
        }
    }
}
