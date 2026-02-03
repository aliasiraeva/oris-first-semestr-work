package ru.itis.oris.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DataSource {

    private static final String URL = "jdbc:postgresql://localhost:5432/first_semestr_work_db";
    private static final String USERNAME = "oris";
    private static final String PASSWORD = "oris";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }
}

