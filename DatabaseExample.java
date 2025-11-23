import java.sql.*;

public class DatabaseExample {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/hello"; // Database name is 'hello'
        String user = "root"; // Change if your MySQL username is different
        String password = "pes2020mobile"; // <-- Replace with your actual password

        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establish connection
            Connection con = DriverManager.getConnection(url, user, password);

            // Insert a new record
            String insertQuery = "INSERT INTO students (id, name) VALUES (?, ?)";
            PreparedStatement insertStmt = con.prepareStatement(insertQuery);
            insertStmt.setInt(1, 1); // id value
            insertStmt.setString(2, "John"); // name value
            int rowsInserted = insertStmt.executeUpdate();

            // Update the inserted record
            String updateQuery = "UPDATE students SET name = ? WHERE id = ?";
            PreparedStatement updateStmt = con.prepareStatement(updateQuery);
            updateStmt.setString(1, "Johnny");
            updateStmt.setInt(2, 1); // Match id value
            int rowsUpdated = updateStmt.executeUpdate();

            // Output the operation results
            System.out.println("Rows inserted: " + rowsInserted);
            System.out.println("Rows updated: " + rowsUpdated);

            // Close statements and connection
            insertStmt.close();
            updateStmt.close();
            con.close();

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("SQL Exception:");
            e.printStackTrace();
        }
    }
}
