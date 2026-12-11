import java.util.*;

public class Lab_01_03_CollectionsRecordManager {
    private static ArrayList<Student> studentList = new ArrayList<>();
    private static HashSet<Integer> uniqueIds = new HashSet<>();
    private static HashMap<Integer, Student> studentMap = new HashMap<>();

    public static void addStudent(int rollNo, String name, double marks) {
        if (!uniqueIds.add(rollNo)) {
            System.out.println("Duplicate Roll Number not allowed: " + rollNo);
            return;
        }
        Student s = new Student(rollNo, name, marks);
        studentList.add(s);
        studentMap.put(rollNo, s);
        System.out.println("Added: " + s);
    }

    public static void displayStudents() {
        System.out.println("\n--- All Students ---");
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    public static void searchById(int rollNo) {
        Student s = studentMap.get(rollNo);
        System.out.println(s != null ? "Found: " + s : "Student not found with RollNo: " + rollNo);
    }

    public static void updateStudent(int rollNo, String newName, double newMarks) {
        Student s = studentMap.get(rollNo);
        if (s != null) {
            s.name = newName;
            s.marks = newMarks;
            System.out.println("Updated: " + s);
        } else {
            System.out.println("Student not found for update.");
        }
    }

    public static void deleteStudent(int rollNo) {
        Student s = studentMap.remove(rollNo);
        if (s != null) {
            uniqueIds.remove(rollNo);
            studentList.remove(s);
            System.out.println("Deleted RollNo: " + rollNo);
        } else {
            System.out.println("Student not found for deletion.");
        }
    }

    public static void sortByMarks() {
        studentList.sort(Comparator.comparingDouble(s -> s.marks));
        System.out.println("\n--- Sorted by Marks (Ascending) ---");
        displayStudents();
    }

    public static void main(String[] args) {
        addStudent(101, "Aarav", 88.5);
        addStudent(102, "Diya", 94.0);
        addStudent(103, "Rohan", 76.5);
        addStudent(101, "Duplicate", 60.0);

        displayStudents();
        searchById(102);
        updateStudent(103, "Rohan Sharma", 82.0);
        sortByMarks();
        deleteStudent(101);
        displayStudents();
    }
}
