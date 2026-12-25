package com.adarsh.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private DatabaseConnection(){}

    public static Connection getConnection() throws SQLException {

        String url = System.getenv().getOrDefault(
                "DB_URL",
                "jdbc:mysql://localhost:3306/student_management"
        );
        String user = System.getenv().getOrDefault("DB_USER", "CodeBlooded");
        String password = System.getenv("DB_PASSWORD");

        if (password == null) throw new IllegalStateException("Set DB_PASSWORD environment variable");

        return DriverManager.getConnection(url, user, password);

    }

}
