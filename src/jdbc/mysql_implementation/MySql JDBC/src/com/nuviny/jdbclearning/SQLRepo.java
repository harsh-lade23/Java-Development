package com.nuviny.jdbclearning;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SQLRepo {
    public static void main(String[] args) {

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/jdbclearning";
            String user = "root";
            String pass = "hars1h";

            Connection connection =  DriverManager.getConnection(url, user, pass);


            Statement statement = connection.createStatement();

            String query = "Select * from student";
            statement.executeQuery(query);
        } catch (ClassNotFoundException e) {
            System.out.println(e.getLocalizedMessage());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
