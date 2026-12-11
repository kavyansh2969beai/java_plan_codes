public class Lab_07_09_ThreadControl {
    public static void main(String[] args) throws InterruptedException {
        Thread task1 = new Thread(() -> {
            System.out.println("Task 1 started.");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Task 1 interrupted.");
            }
            System.out.println("Task 1 completed.");
        });

        Thread task2 = new Thread(() -> {
            System.out.println("Task 2 started (waiting for Task 1 via join).");
            try {
                task1.join();
                Thread.sleep(400);
            } catch (InterruptedException e) {
                System.out.println("Task 2 interrupted.");
            }
            System.out.println("Task 2 completed after Task 1.");
        });

        Thread sleeperTask = new Thread(() -> {
            System.out.println("Sleeper Task going to sleep for 5 seconds...");
            try {
                Thread.sleep(5000);
                System.out.println("Sleeper Task woke up normally.");
            } catch (InterruptedException e) {
                System.out.println("Sleeper Task was interrupted while sleeping!");
            }
        });

        task1.start();
        task2.start();
        sleeperTask.start();

        Thread.sleep(1000);
        System.out.println("Main thread interrupting Sleeper Task...");
        sleeperTask.interrupt();
    }
}
