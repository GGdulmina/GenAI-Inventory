package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        // 1. Ask the Operating System (or Docker) for the credentials
        String dbHost = System.getenv("DB_HOST");
        String dbUser = System.getenv("DB_USER");
        String dbPassword = System.getenv("DB_PASSWORD");
        String dbName = System.getenv("DB_NAME");

        // 2. Safety Net: If they are missing (e.g., you run it locally without Docker), use defaults
        if (dbHost == null) dbHost = "localhost";
        if (dbUser == null) dbUser = "root";
        if (dbPassword == null) dbPassword = "NewPassword123!";
        if (dbName == null) dbName = "inventory_db";

        // 3. Construct the URL dynamically
        String url = "jdbc:mysql://" + dbHost + ":3306/" + dbName;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, dbUser, dbPassword);
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL driver not found", e);
        }
    }
}