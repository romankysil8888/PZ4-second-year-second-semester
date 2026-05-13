class SafeTicketOffice {
    private int availableTickets = 10;

    public synchronized void buyTicket(String threadName) {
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

public class SynchronizedExample {
    public static void main(String[] args) {
        SafeTicketOffice office = new SafeTicketOffice();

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