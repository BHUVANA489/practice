package connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedDemo {


		public static void main(String[] args) throws ClassNotFoundException, SQLException {
			 Class.forName("com.mysql.jdbc.Driver");
				//get the connection
			   String url="jdbc:mysql://localhost:3307/javaadvance";
			   String user="root";
			   String pwd="MyNewPass@123";
			  Connection conn=DriverManager.getConnection(url, user, pwd);
			  
			  //insert  record by using prepared statement
//			  PreparedStatement psmt=conn.prepareStatement("insert into student values(?,?,?) ");
//			  
//        psmt.setInt(1,3);
//			  psmt.setString(2,"bhuvana");
//			  psmt.setInt(3,28);
//			  
//			   int recording=psmt.executeUpdate();
//			   System.out.println("done:"+recording);
//			   
			   
//PreparedStatement psmt=conn.prepareStatement("select * from Student");
//			     ResultSet rs =psmt.executeQuery();
//			     while(rs.next()) {
//			    	 System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getInt(3));
//			     }
//			  PreparedStatement psmt=conn.prepareStatement("update student set s_name=? where s_id=?");
//			   psmt.setString(3, "bhuvana");
//			   psmt.setInt(2,13);
//			   int updated = psmt.executeUpdate();
//			   System.out.println("upadted:"+updated);
			     
//			   PreparedStatement psmt = conn.prepareStatement("delete from student where s_id=?");
//		   psmt.setInt(1,223);
//			int del =  psmt.executeUpdate();
//			System.out.println("deleted:"+del);
			   
		}

	}
