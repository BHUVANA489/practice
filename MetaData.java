package connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;

public class MetaData {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3307";
		   String user="root";
		   String pwd="MyNewPass@123";
		  Connection conn=DriverManager.getConnection(url, user, pwd);
		  
		  //Statement stmt=conn.createStatement();
		    Statement stmt= conn.createStatement();
		    stmt.execute("Use javaadvance");
		   ResultSet rs=stmt.executeQuery("select * from student");
		   ResultSetMetaData rsmd=rs.getMetaData();
		   int count = rsmd.getColumnCount();
		   System.out.println("count is:"+count);
		   for(int i = 1; i<=count;i++) {
			   System.out.print(rsmd.getColumnName(i)+" \t");
			   
		   }
		   System.out.println();
		   System.out.println();
		   
		 while(rs.next()) {
			 for(int i = 1; i<=count;i++)
			 {
				 System.out.print(rs.getString(i)+" \t");
			 }

	}

}
}
