import java.sql.*;

public class Lab_43_46_JDBCMetadata {
    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            DatabaseMetaData dbMeta = conn.getMetaData();
            System.out.println("=== Database Metadata ===");
            System.out.println("Product Name: " + dbMeta.getDatabaseProductName());
            System.out.println("Product Version: " + dbMeta.getDatabaseProductVersion());
            System.out.println("Driver Name: " + dbMeta.getDriverName());
            System.out.println("Driver Version: " + dbMeta.getDriverVersion());

            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT * FROM Student")) {
                ResultSetMetaData rsMeta = rs.getMetaData();
                int colCount = rsMeta.getColumnCount();
                System.out.println("\n=== ResultSet Metadata (Column Count: " + colCount + ") ===");
                for (int i = 1; i <= colCount; i++) {
                    System.out.printf("Col %d: %s (%s) - Table: %s%n",
                            i, rsMeta.getColumnName(i), rsMeta.getColumnTypeName(i), rsMeta.getTableName(i));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
