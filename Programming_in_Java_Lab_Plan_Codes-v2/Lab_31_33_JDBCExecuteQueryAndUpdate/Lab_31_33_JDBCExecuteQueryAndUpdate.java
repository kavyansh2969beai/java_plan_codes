import java.sql.*;
import java.util.Scanner;

public class Lab_31_33_JDBCExecuteQueryAndUpdate {
    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement();
             Scanner sc = new Scanner(System.in)) {

            System.out.print("Enter ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Course: ");
            String course = sc.nextLine();
            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            int rows = stmt.executeUpdate("INSERT INTO Student VALUES (" + id + ", '" + name + "', '" + course + "', " + marks + ")");
            System.out.println("Inserted rows: " + rows);

            rows = stmt.executeUpdate("UPDATE Student SET marks = marks + 2 WHERE id = " + id);
            System.out.println("Updated rows: " + rows);

            ResultSet rs = stmt.executeQuery("SELECT * FROM Student");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("name") + " - " + rs.getDouble("marks"));
            }

            rows = stmt.executeUpdate("DELETE FROM Student WHERE id = " + id);
            System.out.println("Deleted rows: " + rows);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
