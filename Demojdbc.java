package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Demojdbc {
    Connection con;
    Statement stmt;

    // Connection with DB
    public void connect() {
        try {
            // 1. Load driver class into memory
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish connection
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/account?useSSL=false&serverTimezone=UTC",
                "root",
                "root"
            );

            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void dMlOperations() {
        if(con != null) {
            try {
                stmt = con.createStatement();
                int updateCount = stmt.executeUpdate("INSERT INTO account VALUES(101,'savings',500)");
                if(updateCount > 0) {
                    System.out.println("Query executed successfully");
                } else {
                    System.out.println("Query failed");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Connection not established. Cannot perform DML operations.");
        }
    }

    public static void main(String[] args) {
        Demojdbc j = new Demojdbc();
        j.connect();
        j.dMlOperations();
    }
}
