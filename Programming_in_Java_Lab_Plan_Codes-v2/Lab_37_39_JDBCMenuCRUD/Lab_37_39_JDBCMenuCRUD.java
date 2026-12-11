import java.sql.*;
import java.util.Scanner;

public class Lab_37_39_JDBCMenuCRUD {
    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Scanner sc = new Scanner(System.in)) {

            while (true) {
                System.out.println("\n1-Add | 2-Display All | 3-Search by ID | 4-Update | 5-Delete | 6-Exit");
                System.out.print("Choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1 -> {
                        System.out.print("ID, Name, Course, Marks: ");
                        int id = sc.nextInt();
                        String name = sc.next();
                        String course = sc.next();
                        double marks = sc.nextDouble();
                        try (PreparedStatement ps = conn.prepareStatement("INSERT INTO Student VALUES (?, ?, ?, ?)")) {
                            ps.setInt(1, id); ps.setString(2, name);
                            ps.setString(3, course); ps.setDouble(4, marks);
                            ps.executeUpdate();
                            System.out.println("Record added.");
                        }
                    }
                    case 2 -> {
                        try (Statement st = conn.createStatement();
                             ResultSet rs = st.executeQuery("SELECT * FROM Student")) {
                            while (rs.next()) {
                                System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getString(3) + " | " + rs.getDouble(4));
                            }
                        }
                    }
                    case 3 -> {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        try (PreparedStatement ps = conn.prepareStatement("SELECT * FROM Student WHERE id = ?")) {
                            ps.setInt(1, id);
                            ResultSet rs = ps.executeQuery();
                            if (rs.next()) System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getDouble(4));
                            else System.out.println("Not found.");
                        }
                    }
                    case 4 -> {
                        System.out.print("Enter ID and new Marks: ");
                        int id = sc.nextInt();
                        double marks = sc.nextDouble();
                        try (PreparedStatement ps = conn.prepareStatement("UPDATE Student SET marks = ? WHERE id = ?")) {
                            ps.setDouble(1, marks); ps.setInt(2, id);
                            System.out.println("Rows updated: " + ps.executeUpdate());
                        }
                    }
                    case 5 -> {
                        System.out.print("Enter ID to delete: ");
                        int id = sc.nextInt();
                        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM Student WHERE id = ?")) {
                            ps.setInt(1, id);
                            System.out.println("Rows deleted: " + ps.executeUpdate());
                        }
                    }
                    case 6 -> {
                        System.out.println("Exiting...");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
