/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;

import java.sql.*;

//Singleton class that Ensures only one connection instance exists throughout the application
public class DBConnection {
    private static Connection con;
    private static final String USER ="root";
    private static final String PASSWORD = "Jj123456";

    //Private constructor prevents direct instantiation
    private DBConnection(){}
    
    //Returns the database connection instance or creates the connection if it does not already exist     
    public static synchronized Connection getConnection() throws Exception {
        if (con == null) {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/hr_system", USER, PASSWORD
            );
        } 
        return con;
    }
}
