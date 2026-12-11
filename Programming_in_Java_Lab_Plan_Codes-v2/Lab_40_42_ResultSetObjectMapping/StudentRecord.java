public class StudentRecord {
    int id;
    String name;
    String course;
    double marks;

    public StudentRecord(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "StudentRecord{id=" + id + ", name='" + name + "', course='" + course + "', marks=" + marks + "}";
    }
}
