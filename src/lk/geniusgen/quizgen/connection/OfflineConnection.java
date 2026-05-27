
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
    
    public static Connection startConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            if(conn == null){
                conn = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/"+DATABASE,USERNAME,PASSWORD);
            }
        }catch(SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }
        return conn;
    }
    
    public static ResultSet executeSearch(String query) throws SQLException{
        Statement s = startConnection().createStatement();
        ResultSet rs = s.executeQuery(query);
        return rs;
    }
    
    public static void executeIUD(String query) throws SQLException{
        Statement s = startConnection().createStatement();
        s.executeUpdate(query);
    }
}
