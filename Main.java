class Canceller extends Thread {
    private Hall hall;
    private Statistics stats;
    private volatile boolean working = true;
 
    Canceller(Hall hall, Statistics stats) {
        this.hall = hall;
        this.stats = stats;
        setDaemon(true);
    }
 
    void finish() { working = false; }
 
    public void run() {
        while (working) {
            int n = hall.releaseExpired();
            if (n > 0) {
                stats.expired.addAndGet(n);
                System.out.println("[Таймер] отменено неоплаченных броней: " + n);
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
 
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Hall hall = new Hall(5, 8);
        Statistics stats = new Statistics();
        long holdMs = 1000;
 
        Canceller canceller = new Canceller(hall, stats);
        canceller.start();
 
        int usersCount = 8;
        User[] users = new User[usersCount];
        for (int i = 0; i < usersCount; i++) {
            users[i] = new User("Пользователь-" + (i + 1), hall, stats, holdMs, 6);
        }
        for (int i = 0; i < usersCount; i++) users[i].start();
        for (int i = 0; i < usersCount; i++) users[i].join();
 
        Thread.sleep(1500);
        canceller.finish();
        int rest = hall.releaseExpired();
        stats.expired.addAndGet(rest);
 
        System.out.println();
        System.out.println("Зал в конце (. свободно, R бронь, X продано):");
        hall.print();
        System.out.println();
        stats.print();
 
        int sold = hall.countSold();
        System.out.println();
        System.out.println("Мест X в зале: " + sold + ", билетов в статистике: " + stats.ticketsSold.get());
        if (sold == stats.ticketsSold.get()) {
            System.out.println("Проверка пройдена: двойной продажи нет.");
        } else {
            System.out.println("ОШИБКА: числа не совпали!");
        }
    }
}
