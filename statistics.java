import java.util.concurrent.atomic.AtomicInteger;

public class Statistics {
    AtomicInteger attempts = new AtomicInteger();
    AtomicInteger reserved = new AtomicInteger();
    AtomicInteger failed = new AtomicInteger();
    AtomicInteger paid = new AtomicInteger();
    AtomicInteger expired = new AtomicInteger();
    AtomicInteger latePayment = new AtomicInteger();
    AtomicInteger ticketsSold = new AtomicInteger();

    public void print() {
        System.out.println("----- СТАТИСТИКА -----");
        System.out.println("Всего попыток бронирования: " + attempts.get());
        System.out.println("Успешных бронирований:      " + reserved.get());
        System.out.println("Неуспешных (места заняты):  " + failed.get());
        System.out.println("Оплачено броней:            " + paid.get());
        System.out.println("Отменено по таймеру:        " + expired.get());
        System.out.println("Оплата опоздала:            " + latePayment.get());
        System.out.println("Продано билетов:            " + ticketsSold.get());
    }
}
