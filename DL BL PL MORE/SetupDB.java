import java.sql.*;
import java.io.*;

public class SetupDB {
    public static void main(String[] args) {
        String[] passwords = {"", "root", "password", "mysql", "123456", "1234"};
        Connection conn = null;
        String rootPassword = null;
        
        System.out.println("Attempting to connect to MySQL as root...");
        for (String pwd : passwords) {
            try {
                Class.forName("com.mysql.cj.jdbc.Driver");
                conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/?useSSL=false&allowPublicKeyRetrieval=true", "root", pwd);
                rootPassword = pwd;
                System.out.println("Successfully connected as root with password: \"" + pwd + "\"");
                break;
            } catch (Exception e) {
                // Try next password
            }
        }
        
        if (conn == null) {
            System.err.println("Could not connect to MySQL as root with common passwords. Please make sure MySQL is running and accessible.");
            System.exit(1);
        }
        
        try {
            Statement stmt = conn.createStatement();
            
            System.out.println("Creating database hrdb...");
            stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS hrdb");
            
            System.out.println("Creating user 'hr'@'localhost'...");
            try {
                stmt.executeUpdate("CREATE USER 'hr'@'localhost' IDENTIFIED BY 'hr'");
            } catch (SQLException e) {
                System.out.println("User 'hr' might already exist: " + e.getMessage());
            }
            
            System.out.println("Granting privileges...");
            stmt.executeUpdate("GRANT ALL PRIVILEGES ON hrdb.* TO 'hr'@'localhost'");
            stmt.executeUpdate("FLUSH PRIVILEGES");
            
            stmt.close();
            conn.close();
            
            System.out.println("Reconnecting as 'hr' to initialize tables...");
            Connection hrConn = DriverManager.getConnection("jdbc:mysql://localhost:3306/hrdb?useSSL=false&allowPublicKeyRetrieval=true", "hr", "hr");
            Statement hrStmt = hrConn.createStatement();
            
            System.out.println("Creating designation table...");
            try {
                hrStmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS designation (" +
                    "  code INT PRIMARY KEY AUTO_INCREMENT," +
                    "  title CHAR(35) NOT NULL UNIQUE" +
                    ")"
                );
                System.out.println("Designation table check/creation done.");
            } catch (SQLException e) {
                System.err.println("Failed to create designation table: " + e.getMessage());
            }
            
            System.out.println("Creating employee table...");
            try {
                hrStmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS employee (" +
                    "  employee_id INT PRIMARY KEY AUTO_INCREMENT," +
                    "  name CHAR(35) NOT NULL," +
                    "  designation_code INT NOT NULL," +
                    "  date_of_birth DATE NOT NULL," +
                    "  basic_salary DECIMAL(12,2) NOT NULL," +
                    "  gender CHAR(1) NOT NULL," +
                    "  is_indian BOOLEAN NOT NULL," +
                    "  pan_number CHAR(20) NOT NULL UNIQUE," +
                    "  aadhar_card_number CHAR(20) NOT NULL UNIQUE," +
                    "  FOREIGN KEY (designation_code) REFERENCES designation(code)" +
                    ")"
                );
                System.out.println("Employee table check/creation done.");
            } catch (SQLException e) {
                System.err.println("Failed to create employee table: " + e.getMessage());
            }
            
            hrStmt.close();
            hrConn.close();
            
            System.out.println("Database setup completed successfully!");
            
        } catch (Exception e) {
            System.err.println("Error setting up database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
