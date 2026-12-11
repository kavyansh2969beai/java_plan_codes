import java.util.concurrent.*;

public class Lab_25_27_CallableFutureScheduled {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Callable<Integer> factorialTask = () -> {
            int fact = 1;
            for (int i = 1; i <= 5; i++) fact *= i;
            return fact;
        };

        Callable<Integer> squareTask = () -> 12 * 12;

        Callable<Integer> sumTask = () -> {
            int sum = 0;
            for (int i = 1; i <= 10; i++) sum += i;
            return sum;
        };

        Future<Integer> f1 = executor.submit(factorialTask);
        Future<Integer> f2 = executor.submit(squareTask);
        Future<Integer> f3 = executor.submit(sumTask);

        System.out.println("Factorial(5) = " + f1.get());
        System.out.println("Square(12)   = " + f2.get());
        System.out.println("Sum(1..10)   = " + f3.get());
        executor.shutdown();

        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        System.out.println("Scheduling delayed task (2 seconds)...");
        scheduler.schedule(() -> System.out.println("Delayed scheduled task executed!"), 2, TimeUnit.SECONDS);
        scheduler.shutdown();
    }
}
