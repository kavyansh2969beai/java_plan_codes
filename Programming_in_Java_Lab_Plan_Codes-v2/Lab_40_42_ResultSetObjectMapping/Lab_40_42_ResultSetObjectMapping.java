import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Lab_40_42_ResultSetObjectMapping {
    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        List<StudentRecord> students = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, name, course, marks FROM Student")) {

            while (rs.next()) {
                StudentRecord s = new StudentRecord(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("course"),
                        rs.getDouble("marks")
                );
                students.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        students.forEach(System.out::println);
    }
}
