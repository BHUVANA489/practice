package connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseCreation {
	public static void main(String[] args) throws SQLException {
		
		//get the connection
	   String url="jdbc:mysql://localhost:3307";
	   String user="root";
	   String pwd="MyNewPass@123";

		  Connection conn=DriverManager.getConnection(url, user, pwd);
		    Statement stmt=conn.createStatement();
//	         boolean result = stmt.execute("create database javaadvance");
//         System.out.println("database created;"+result);
		    stmt.execute("Use javaadvance");
		         
//		         boolean created=stmt.execute("create table student("
//		         		+ "s_id int ,"
//		         		+ "s_name varchar(20),"
//		        		 +"s_age int" +")");
//		         System.out.println("table created:"+created);
//		           
		         
//		        int inserted =stmt.executeUpdate("INSERT INTO student VALUES(2,'anil',24)");
////		        
	    ResultSet res= stmt.executeQuery("select * from student");
		       while(res.next()) {
		    	   int id = res.getInt(1);
		    	   String name = res.getString(2);
		    	   int age =res.getInt(3);
		    	   System.out.println(id+" "+name+" "+age);
		       }    
	       // System.out.println("inserted:"+inserted);
		        
		       
		      // update
//	       int result=stmt.executeUpdate("update student set s_age= 28 where s_id=2");
//		       System.out.println("update record:"+result);
//		       
		    
		    //deletequery
//		    int deleted=stmt.executeUpdate("delete from student where s_id=2");
//		    System.out.println("successfully deleted:"+deleted);
//		    
	}

}
