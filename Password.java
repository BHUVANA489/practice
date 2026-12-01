package connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Password {
	
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.jdbc.Driver");
		String url="jdbc:mysql://localhost:3307/LoginDB";
		   String user="root";
		   String pwd="MyNewPass@123";
		  Connection conn=DriverManager.getConnection(url, user, pwd);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Username:");
        String username = sc.next();

        System.out.println("Enter Password:");
        String password = sc.next();
		 
		  String query = "SELECT * FROM users WHERE username=? AND password=?";
		  PreparedStatement ps=conn.prepareStatement(query);
		  ps.setString(1, username);
	        ps.setString(2, password);

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            System.out.println("Login Successful");
	        } else {
	            System.out.println("Invalid Credentials");
	        }
	        

	        conn.close();
	        sc.close();

	}

}
