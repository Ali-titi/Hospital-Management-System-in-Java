package Connectivity;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private final static String url ="jdbc:postgresql://localhost:5432/HospitalManagement";
    private final static String user= "postgres";
    private final static String password= "12345";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);

    }
}
