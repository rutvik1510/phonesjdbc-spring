package org.example.Connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class jdbcConnection {


    public static Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/phones";
        String username = "root";
        String password = "@Ap10m3964";
        Connection connection;
        try{
            connection= DriverManager.getConnection(url, username, password);
        }
        catch(Exception e){
            throw new RuntimeException(e);
        }
        return connection;
    }
}

