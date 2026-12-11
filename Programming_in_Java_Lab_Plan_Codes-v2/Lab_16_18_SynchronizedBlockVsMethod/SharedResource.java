public class SharedResource {
    private int count = 0;

    public void taskWithSyncBlock(String worker) {
        try { Thread.sleep(200); } catch (InterruptedException ignored) {}

        synchronized (this) {
            count++;
            System.out.println(worker + " updated count (Sync Block): " + count);
        }
    }

    public synchronized void taskWithSyncMethod(String worker) {
        try { Thread.sleep(200); } catch (InterruptedException ignored) {}
        count++;
        System.out.println(worker + " updated count (Sync Method): " + count);
    }
}
