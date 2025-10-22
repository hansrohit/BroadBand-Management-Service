package model;
import java.sql.*;

public class DbConnection implements DbConnectionInterface{
    public Connection getConnection() {
        Connection conn=null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            try{
                String url = "jdbc:mysql://localhost:3306/broadband";
                String user = "root";
                String password = "";
                conn=DriverManager.getConnection(url, user, password);
            }
            catch (SQLException e){
                System.out.println("Trouble having Connection. "+e);
            }
        }
        catch (ClassNotFoundException e){
            System.out.println("Load the Driver");
        }
        return conn;
    }
}