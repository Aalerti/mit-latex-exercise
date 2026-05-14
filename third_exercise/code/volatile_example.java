public class VolatileExample {
    private static volatile boolean running = true;

    public static void main(String[] args) throws InterruptedException {
        Thread worker = new Thread(() -> {
            while (running) {
                // do some work
            }
            System.out.println("Поток остановлен");
        });

        worker.start();
        Thread.sleep(100);
        running = false;
    }
}