public class Lab_10_12_ThreadLifecycleAndDaemon {
    public static void main(String[] args) throws InterruptedException {
        final Object lock = new Object();

        Thread worker = new Thread(() -> {
            try {
                Thread.sleep(300); // TIMED_WAITING
                synchronized (lock) {
                    lock.wait(); // WAITING
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Lifecycle-Worker");

        worker.setPriority(Thread.MAX_PRIORITY);
        System.out.println("1. State after creation: " + worker.getState()); // NEW

        worker.start();
        System.out.println("2. State right after start(): " + worker.getState()); // RUNNABLE

        Thread.sleep(100);
        System.out.println("3. State during sleep(): " + worker.getState()); // TIMED_WAITING

        Thread.sleep(300);
        System.out.println("4. State during wait(): " + worker.getState()); // WAITING

        synchronized (lock) {
            lock.notify();
        }
        worker.join();
        System.out.println("5. State after completion: " + worker.getState()); // TERMINATED

        Thread daemonThread = new Thread(() -> {
            while (true) {
                System.out.println("Daemon background thread running...");
                try { Thread.sleep(200); } catch (InterruptedException e) { break; }
            }
        });
        daemonThread.setDaemon(true);
        daemonThread.setPriority(Thread.MIN_PRIORITY);
        daemonThread.start();
        Thread.sleep(450);
        System.out.println("Main exiting; JVM will terminate daemon thread automatically.");
    }
}
