package com.himanshu;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    static String url = "jdbc:mysql://localhost:3306/student_db";
    static String user = "root";
    static String password = "password";
    public static Connection getConnection()  throws SQLException{
        
            Connection con = DriverManager.getConnection(url, user, password);
             return con;
       
    }
   
}
