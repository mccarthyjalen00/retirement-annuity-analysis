package com.annuity.database;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseManager {

    private static final String URL = "jdbc:mysql://localhost:3306/retirement_db";
    private static final String USER = "root";
    private static final String PASSWORD = "password";

    public static Connection connect() {

        try {
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to database");
            return conn;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}