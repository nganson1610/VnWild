package com.example.vnwild.config;
import  java.sql.Connection;
import  java.sql.DriverManager;
import  java.sql.SQLException;
import javax.swing.*;

public class DBContext {
    private  static final String URL = "jdbc:mysql://localhost:3306/vnwild" +
            "?useSSL=false&serverTimezone=Asia/Ho_Chi_Minh " +
            "&characterEncoding=UTF-8";
    private static  final  String USER = "root";
    private  static final  String PASSWORD = "Abc12345+";

    public  static Connection getConnection() throws SQLException
    {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(URL,USER,PASSWORD);
            return  connection;
        }
        catch (Exception e){
            e.printStackTrace();
            return  null;
        }

    }

}
