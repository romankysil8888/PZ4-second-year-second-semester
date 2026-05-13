public class ThreadLifecycleExample {
    public static void main(String[] args) throws InterruptedException {
        Thread myThread = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        System.out.println("1. Пiсля створення: " + myThread.getState());

        myThread.start();

        System.out.println("2. Пiсля виклику start(): " + myThread.getState());

        Thread.sleep(100);

        System.out.println("3. Пiд час виконання (sleep): " + myThread.getState());

        myThread.join();

        System.out.println("4. Пiсля завершення: " + myThread.getState());
    }
}