import java.io.Serializable;

public class StudentFileRecord implements Serializable {
    int rollNo;
    String name;
    double marks;

    public StudentFileRecord(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo + "," + name + "," + marks;
    }
}
