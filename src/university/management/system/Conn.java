package university.management.system;

import java.sql.*;

public class Conn {
    
    Connection c; 
    Statement s;
    
    Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Step 1 Register the Driver Class
            c = DriverManager.getConnection("jdbc:mysql://localhost:3306/universitymanagementsystem", "root", "Pranali"); // Step 2 Create a Connection
            s = c.createStatement(); // Step 3 Create a Statement
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}
