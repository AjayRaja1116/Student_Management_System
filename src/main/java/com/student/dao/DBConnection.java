
package com.student.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.io.InputStream;
import java.io.IOException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() {

        Properties properties = new Properties();

        try (InputStream input = DBConnection.class
                .getClassLoader()
                .getResourceAsStream("db.properties")) {

            if (input == null) {
                System.out.println("db.properties file not found!");
                return null;
            }

            properties.load(input);

            String url = properties.getProperty("db.url");
            String username = properties.getProperty("db.username");
            String password = properties.getProperty("db.password");

            Connection con = DriverManager.getConnection(
                    url, username, password);

            System.out.println("Database Connected Successfully!");

            return con;

        } catch (IOException e) {

            System.out.println("Error reading database configuration!");
            e.printStackTrace();
            return null;

        } catch (SQLException e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
