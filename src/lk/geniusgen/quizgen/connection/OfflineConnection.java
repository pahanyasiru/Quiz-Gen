
package lk.geniusgen.quizgen.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;


public class OfflineConnection {
    
    private static final String DATABASE = "quiz_gen";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "P@h@n123";
    private static Connection conn;
    
    public static Connection startConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            if (conn == null || conn.isClosed()) {
                conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/" + DATABASE, USERNAME, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found.", e);
        }
        return conn;
    }
    
    public static ResultSet executeSearch(String query) throws SQLException {
        Connection connection = startConnection();
        if (connection == null) {
            throw new SQLException("Database connection is unavailable.");
        }
        Statement s = connection.createStatement();
        ResultSet rs = s.executeQuery(query);
        return rs;
    }
    
    public static void executeIUD(String query) throws SQLException {
        Connection connection = startConnection();
        if (connection == null) {
            throw new SQLException("Database connection is unavailable.");
        }
        Statement s = connection.createStatement();
        s.executeUpdate(query);
    }
}
