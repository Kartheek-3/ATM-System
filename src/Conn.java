
import java.sql.*;

public class Conn {
    Connection connection;
    Statement statement;
    public Conn(){
        try{
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/BANKINGSYSTEM","root","admin");
            statement = connection.createStatement();
            System.out.println(statement.toString());
        }catch (Exception e){
            e.printStackTrace();
        }


    }
}