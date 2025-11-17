package utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

   private static final String URL = "jdbc:mysql://localhost:3306/hotel_reservation";
   private static final String USER = "root";
   private static final String PASSWORD = "";

   public static Connection getConnection () {
      Connection con = null;
      try {
         con = DriverManager.getConnection(URL, USER, PASSWORD);
         // System.out.println("Connected !");
      } catch (SQLException e) {
         e.printStackTrace();
      }
      return con;
   }
}
