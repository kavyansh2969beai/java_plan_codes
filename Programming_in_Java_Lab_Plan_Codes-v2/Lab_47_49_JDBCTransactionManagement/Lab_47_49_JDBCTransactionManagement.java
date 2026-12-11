import java.sql.*;

public class Lab_47_49_JDBCTransactionManagement {
    private static final String URL = "jdbc:mysql://localhost:3306/college_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static void main(String[] args) {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            conn.setAutoCommit(false);

            try (PreparedStatement debit = conn.prepareStatement("UPDATE Accounts SET balance = balance - ? WHERE acc_id = ?");
                 PreparedStatement credit = conn.prepareStatement("UPDATE Accounts SET balance = balance + ? WHERE acc_id = ?")) {

                debit.setDouble(1, 500.0);
                debit.setInt(2, 101);
                int r1 = debit.executeUpdate();

                credit.setDouble(1, 500.0);
                credit.setInt(2, 102);
                int r2 = credit.executeUpdate();

                if (r1 == 1 && r2 == 1) {
                    conn.commit();
                    System.out.println("Transaction committed successfully.");
                } else {
                    throw new SQLException("Account not found; rolling back transfer.");
                }
            }
        } catch (SQLException e) {
            System.err.println("SQL Error: " + e.getMessage());
            System.err.println("SQLState: " + e.getSQLState() + " | ErrorCode: " + e.getErrorCode());
            if (conn != null) {
                try {
                    conn.rollback();
                    System.err.println("Transaction rolled back.");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            if (conn != null) {
                try { conn.close(); } catch (SQLException ignored) {}
            }
        }
    }
}
