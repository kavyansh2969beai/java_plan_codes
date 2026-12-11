import java.util.*;
import java.util.function.*;

public class Lab_50_51_LambdaAndFunctionalInterfaces {
    public static void main(String[] args) {
        Supplier<List<Employee>> empSupplier = () -> new ArrayList<>(Arrays.asList(
                new Employee(1, "Ananya", 75000),
                new Employee(2, "Vikram", 52000),
                new Employee(3, "Neha", 90000)
        ));

        List<Employee> employees = empSupplier.get();

        // 1. Sort using Anonymous Inner Class
        Collections.sort(employees, new Comparator<Employee>() {
            @Override
            public int compare(Employee e1, Employee e2) {
                return Double.compare(e1.salary, e2.salary);
            }
        });
        System.out.println("Sorted (Anonymous Class): " + employees);

        // 2. Sort using Lambda Expression (descending)
        employees.sort((e1, e2) -> Double.compare(e2.salary, e1.salary));
        System.out.println("Sorted (Lambda Descending): " + employees);

        // Predicate, Function, Consumer + Method Reference
        Predicate<Employee> highEarner = e -> e.salary > 60000;
        Function<Employee, String> toUpperName = e -> e.name.toUpperCase();
        Consumer<String> printer = System.out::println;

        System.out.println("\nHigh Earners:");
        for (Employee e : employees) {
            if (highEarner.test(e)) {
                printer.accept(toUpperName.apply(e));
            }
        }
    }
}
