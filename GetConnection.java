package connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection {
   public static void main(String[] args) throws ClassNotFoundException, SQLException {
	 //load the driver class
	   Class.forName("com.mysql.jdbc.Driver");
		//get the connection
	   String url="jdbc:mysql://localhost:3307";
	   String user="root";
	   String pwd="MyNewPass@123";
	  Connection conn=DriverManager.getConnection(url, user, pwd);
	    if(conn!=null) {
	    	System.out.println("done");
	    }
}
}
