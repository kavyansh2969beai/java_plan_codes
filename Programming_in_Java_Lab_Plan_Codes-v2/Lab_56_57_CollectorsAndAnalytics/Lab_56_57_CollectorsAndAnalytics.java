import java.util.*;
import java.util.stream.*;

public class Lab_56_57_CollectorsAndAnalytics {
    public static void main(String[] args) {
        List<Staff> staffList = Arrays.asList(
                new Staff("Riya", "IT", 85000),
                new Staff("Aman", "HR", 55000),
                new Staff("Karan", "IT", 95000),
                new Staff("Simran", "Finance", 72000),
                new Staff("Dev", "HR", 60000)
        );

        List<String> namesList = staffList.stream().map(Staff::getName).collect(Collectors.toList());
        Set<String> depts = staffList.stream().map(Staff::getDept).collect(Collectors.toSet());
        String joinedNames = staffList.stream().map(Staff::getName).collect(Collectors.joining(", "));

        System.out.println("Names List: " + namesList);
        System.out.println("Departments Set: " + depts);
        System.out.println("Joined Names: " + joinedNames);

        Map<String, List<Staff>> byDept = staffList.stream().collect(Collectors.groupingBy(Staff::getDept));
        Map<String, Long> countByDept = staffList.stream().collect(Collectors.groupingBy(Staff::getDept, Collectors.counting()));
        System.out.println("Grouped by Dept: " + byDept);
        System.out.println("Count by Dept: " + countByDept);

        Map<Boolean, List<Staff>> highPaid = staffList.stream().collect(Collectors.partitioningBy(s -> s.getSalary() >= 70000));
        System.out.println("Partitioned (>=70k): " + highPaid);

        DoubleSummaryStatistics stats = staffList.stream().collect(Collectors.summarizingDouble(Staff::getSalary));
        System.out.printf("Stats -> Count: %d, Avg: %.2f, Min: %.2f, Max: %.2f%n",
                stats.getCount(), stats.getAverage(), stats.getMin(), stats.getMax());
    }
}
