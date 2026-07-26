package com.nuviny.jdbclearning;
import java.sql.*;
class StartApplication {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {

        //Load and register the driver
        Class.forName("com.mysql.cj.jdbc.Driver");

        //Establish the connection
        String url = "jdbc:mysql://localhost:3306/jdbclearning";
        String user = "root";
        String pass = "hars1h";

        Connection connection = DriverManager.getConnection(url, user, pass);

        // Create statement
        Statement statement = connection.createStatement();

        //Writing the query
        String query = "delete from studentInfo where id=1";
        int result =statement.executeUpdate(query);
        //Process the result

        if(result==0) System.out.println("Unable to run the query");
        else System.out.println("Successfully executed the query and "+result+" rows affected.");

        //close the resources
        statement.close();
        connection.close();
    }
}
