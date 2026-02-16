package com.wipro.hostel.util;
import java.sql.*;

public class DBUtil {

    public static Connection getDBConnection() {
        Connection con = null;
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection(
                "jdbc:oracle:thin:@localhost:1521:XE",
                "Harshavino",
                "harsha1234");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
