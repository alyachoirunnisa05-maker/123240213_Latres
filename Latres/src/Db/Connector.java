/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Db;

/**
 *
 * @author MyBook Pro L
 */

import Model.Movie;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Connector 
{
    private static String jdbc_driver = "com.mysql.cj.jdbc.Driver";
    private static String nama_db = "movie";
    private static String url_db = "jdbc:mysql://localhost:3306/" + nama_db;
    private static String username_db = "root";
    private static String password_db = "";
    
    static Connection conn;
    
    public static Connection getConnection()
    {
        try
        {
            System.out.println(url_db);
            
            Class.forName(jdbc_driver);
            conn = DriverManager.getConnection(url_db, username_db, password_db);
            
            System.out.println("Connection success");
        }
        catch (ClassNotFoundException | SQLException exception)
        {
            System.out.println("Connection failed: " + exception.getLocalizedMessage());
        }
        return conn;
    }
}