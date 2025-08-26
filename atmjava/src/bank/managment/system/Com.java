package bank.managment.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Com {
    Connection connection;
    Statement statement;
    public Com(){

      try {
          connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/banksystem", "root", "krishna1072");
          statement= connection.createStatement();
      }
      catch (Exception e){
          e.printStackTrace();
      }

    }

}
