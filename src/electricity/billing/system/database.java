package electricity.billing.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class database {
    Connection conection;
    Statement statement;
    database(){
        try {

            // mysql workbench user = root and password = abhi@123
            Class.forName("com.mysql.cj.jdbc.Driver");
            conection = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/Bill_system", "root", "abhi@123");
            statement= conection.createStatement();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

}
