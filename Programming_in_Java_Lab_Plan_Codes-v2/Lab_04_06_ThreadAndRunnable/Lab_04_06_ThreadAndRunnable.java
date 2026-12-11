public class Lab_04_06_ThreadAndRunnable {
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Worker-Thread-1");
        Thread t2 = new Thread(new MyRunnable(), "Worker-Runnable-2");

        t1.start();
        t2.start();
    }
}
