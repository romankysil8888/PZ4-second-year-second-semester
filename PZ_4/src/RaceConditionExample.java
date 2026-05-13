class TicketOffice {
    private int availableTickets = 10;

    public void buyTicket(String threadName) {
        if (availableTickets > 0) {
            System.out.println(threadName + " перевiряє наявнiсть. Доступно: " + availableTickets);

            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            availableTickets--;
            System.out.println(threadName + " купив бiлет. Залишилось: " + availableTickets);
        } else {
            System.out.println(threadName + " хотiв купити, але бiлетiв немає.");
        }
    }
}

public class RaceConditionExample {
    public static void main(String[] args) {
        TicketOffice office = new TicketOffice();

        Runnable buyer = () -> {
            for (int i = 0; i < 4; i++) {
                office.buyTicket(Thread.currentThread().getName());
            }
        };

        Thread t1 = new Thread(buyer, "Покупець-1");
        Thread t2 = new Thread(buyer, "Покупець-2");
        Thread t3 = new Thread(buyer, "Покупець-3");

        t1.start();
        t2.start();
        t3.start();
    }
}