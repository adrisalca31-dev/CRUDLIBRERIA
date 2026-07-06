package com.myapp;

import java.sql.Connection;
import java.sql.DriverManager;

public class Database {

    private Connection conn;

    public Database() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost/biblioteca",
                    "root",
                    "Admin$1234"
            );

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    public Connection getConnection() {
        return conn;
    }
}