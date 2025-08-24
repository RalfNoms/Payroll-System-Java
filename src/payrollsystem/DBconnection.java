/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package payrollsystem;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.TimeZone;
import javax.swing.JOptionPane;
import java.sql.Connection;


/**
 *
 * @author JOHN MICHAEL
 */
public class DBconnection {


    static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    static final String DB_URL = "jdbc:mysql://localhost:3306/payrollsystem?zeroDateTimeBehavior=CONVERT_TO_NULL";
    static final String USER = "root";
    static final String PASS = "";

    
    public static Connection connectDb() {
        Connection conn;
        try {
            
            conn = DriverManager.getConnection(DB_URL, USER, PASS);
   
            return conn;
        } catch (SQLException e) {
           
            JOptionPane.showMessageDialog(null, "Failed to connect to the database: " + e.getMessage());
            return null;
        }
    }
}
