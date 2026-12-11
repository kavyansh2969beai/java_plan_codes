public class Lab_16_18_SynchronizedBlockVsMethod {
    public static void main(String[] args) throws InterruptedException {
        SharedResource res = new SharedResource();

        long startBlock = System.currentTimeMillis();
        Thread t1 = new Thread(() -> res.taskWithSyncBlock("T1"));
        Thread t2 = new Thread(() -> res.taskWithSyncBlock("T2"));
        t1.start(); t2.start();
        t1.join(); t2.join();
        System.out.println("Time with Synchronized Block: " + (System.currentTimeMillis() - startBlock) + " ms\n");

        long startMethod = System.currentTimeMillis();
        Thread t3 = new Thread(() -> res.taskWithSyncMethod("T3"));
        Thread t4 = new Thread(() -> res.taskWithSyncMethod("T4"));
        t3.start(); t4.start();
        t3.join(); t4.join();
        System.out.println("Time with Synchronized Method: " + (System.currentTimeMillis() - startMethod) + " ms");
    }
}
