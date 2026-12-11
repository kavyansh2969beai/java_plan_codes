public class Lab_13_15_RaceConditionAndSync {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        // 1. Unsynchronized Run
        Thread[] threads1 = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads1[i] = new Thread(() -> {
                for (int j = 0; j < 100; j++) account.depositUnsync(1);
            });
            threads1[i].start();
        }
        for (Thread t : threads1) t.join();
        System.out.println("Expected Balance: 2000 | Actual (Unsynchronized): " + account.getBalance());

        // 2. Synchronized Run
        account.reset();
        Thread[] threads2 = new Thread[10];
        for (int i = 0; i < 10; i++) {
            threads2[i] = new Thread(() -> {
                for (int j = 0; j < 100; j++) account.depositSync(1);
            });
            threads2[i].start();
        }
        for (Thread t : threads2) t.join();
        System.out.println("Expected Balance: 2000 | Actual (Synchronized): " + account.getBalance());
    }
}
