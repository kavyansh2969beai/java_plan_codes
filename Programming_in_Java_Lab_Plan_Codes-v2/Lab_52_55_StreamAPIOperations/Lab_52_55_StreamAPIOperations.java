import java.util.*;
import java.util.stream.*;

public class Lab_52_55_StreamAPIOperations {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(12, 5, 8, 20, 5, 33, 18, 20, 42, 7);

        List<Integer> processed = numbers.stream()
                .filter(n -> n > 6)
                .distinct()
                .sorted()
                .skip(1)
                .limit(5)
                .map(n -> n * 2)
                .collect(Collectors.toList());

        System.out.println("Processed Stream: " + processed);

        long count = numbers.stream().filter(n -> n % 2 == 0).count();
        Optional<Integer> min = numbers.stream().min(Integer::compareTo);
        Optional<Integer> max = numbers.stream().max(Integer::compareTo);
        Optional<Integer> firstBig = numbers.stream().filter(n -> n > 25).findFirst();
        boolean hasFortyTwo = numbers.stream().anyMatch(n -> n == 42);
        int sum = numbers.stream().reduce(0, Integer::sum);

        System.out.println("Even count: " + count + " | Min: " + min.orElse(0) + " | Max: " + max.orElse(0));
        System.out.println("First > 25: " + firstBig.orElse(-1) + " | Any == 42: " + hasFortyTwo + " | Sum: " + sum);

        int loopSum = 0;
        for (int n : numbers) loopSum += n;
        System.out.println("Conventional Loop Sum: " + loopSum);
    }
}
