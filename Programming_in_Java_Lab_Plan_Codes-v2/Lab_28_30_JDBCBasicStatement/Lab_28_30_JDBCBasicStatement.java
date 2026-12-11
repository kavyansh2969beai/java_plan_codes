import java.sql.*;

public class Lab_28_30_JDBCBasicStatement {
    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        String createTableSQL = "CREATE TABLE IF NOT EXISTS Student (id INT PRIMARY KEY, name VARCHAR(50), course VARCHAR(50), marks DOUBLE)";
        String insertSQL = "INSERT IGNORE INTO Student VALUES (1, 'Aarav', 'Java', 89.5), (2, 'Meera', 'DBMS', 92.0)";
        String selectSQL = "SELECT * FROM Student";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement stmt = conn.createStatement()) {

            stmt.execute(createTableSQL);
            stmt.executeUpdate(insertSQL);

            try (ResultSet rs = stmt.executeQuery(selectSQL)) {
                System.out.println("ID | Name | Course | Marks");
                while (rs.next()) {
                    System.out.printf("%d | %s | %s | %.2f%n",
                            rs.getInt("id"), rs.getString("name"),
                            rs.getString("course"), rs.getDouble("marks"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
