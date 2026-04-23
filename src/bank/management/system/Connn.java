package bank.management.system;

import java.sql.*;
public class Connn {
    Connection connection;
    Statement statement;

    public Connn(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver"); // ADD THIS

            String url = "jdbc:mysql://localhost:3306/bankSystem";
            String user = System.getenv("DB_USER");
            String pass = System.getenv("DB_PASS");

            connection = DriverManager.getConnection(url, user, pass);
            statement = connection.createStatement();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
