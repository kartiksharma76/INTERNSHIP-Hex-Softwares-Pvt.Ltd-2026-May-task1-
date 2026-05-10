package src;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conn {
    Connection c;

    public Conn() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/banking_system",
                    "root", // Change to your MySQL username
                    "Kartik@2005" // Change to your MySQL password
            );
            System.out.println("Database Connected Successfully!");
        } catch (Exception e) {
            System.out.println("Database Connection Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
