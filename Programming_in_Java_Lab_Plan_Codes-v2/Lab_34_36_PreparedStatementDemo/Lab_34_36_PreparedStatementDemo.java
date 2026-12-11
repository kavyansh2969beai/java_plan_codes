import java.sql.*;

public class Lab_34_36_PreparedStatementDemo {
    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String insertSQL = "INSERT INTO Student (id, name, course, marks) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSQL)) {
                ps.setInt(1, 105);
                ps.setString(2, "Kabir");
                ps.setString(3, "Operating Systems");
                ps.setDouble(4, 88.0);
                ps.executeUpdate();
                System.out.println("Inserted safely using PreparedStatement.");
            }

            String searchSQL = "SELECT * FROM Student WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(searchSQL)) {
                ps.setInt(1, 105);
                ResultSet rs = ps.executeQuery();
                while (rs.next()) {
                    System.out.println("Found: " + rs.getString("name") + " (" + rs.getDouble("marks") + ")");
                }
            }

            String updateSQL = "UPDATE Student SET marks = ? WHERE id = ?";
            try (PreparedStatement ps = conn.prepareStatement(updateSQL)) {
                ps.setDouble(1, 91.5);
                ps.setInt(2, 105);
                ps.executeUpdate();
                System.out.println("Updated marks safely.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
