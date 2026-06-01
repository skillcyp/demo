package org.example.demo20;

import javafx.application.Platform;

import java.sql.*;

public class DBHandler {
    Connection connection;
    public void DBConnection() throws ClassNotFoundException, SQLException {
        Class.forName("org.postgresql.Driver");
        String url = "jdbc:postgresql://localhost:5432/postgres";
        String user = "postgres";
        String password = "123";
        connection = DriverManager.getConnection(url,user,password);
    }
    public ResultSet qxecuteQuery(String query) throws SQLException {
        if (connection==null||connection.isClosed()){
            System.out.println("");
            return null;
        }else {
            PreparedStatement pr = connection.prepareStatement(query);
            ResultSet rs = pr.executeQuery();
            return rs;
        }
    }
}
