import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConnDemo {
    public static void main(String args[]){
        Connection connection;
        Statement statement;
        try{
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/BANKINGSYSTEM","rootuser","password");
            statement = connection.createStatement();
            System.out.println(statement.toString());
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
