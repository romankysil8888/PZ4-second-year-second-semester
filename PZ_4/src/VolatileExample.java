class WorkerThread extends Thread {
    private volatile boolean running = true;

    public void stopWorker() {
        running = false;
    }

    @Override
    public void run() {
        int count = 1;
        while (running) {
            System.out.println("Потiк працює... Iтерацiя: " + count++);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Потiк безпечно завершив роботу.");
    }
}

public class VolatileExample {
    public static void main(String[] args) {
        WorkerThread worker = new WorkerThread();

        worker.start();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Головний потiк дає команду на зупинку...");
        worker.stopWorker();
    }
}