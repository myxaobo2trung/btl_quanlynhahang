package com.nhahang.utils;

import java.sql.Connection;
import java.sql.DriverManager;
// class này để kết nối với db
public class ConnectDB {
    public static Connection getConnect() {
        Connection con = null;
        String url = "jdbc:mysql://localhost:3306/quanlynhahang";
        String user = "root";
        String password = "";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, password);
        } catch (Exception er) {
            er.printStackTrace();
        }return con;
    }
    public static void main(String[] args) {
        ConnectDB connectDB = new ConnectDB();
        Connection connection = connectDB.getConnect();
        System.out.println(connection);
        System.out.println("Kết nối thành công");
    }
}
