package crudoperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class TableCreation {
      public static void main(String[] args) throws SQLException {
    	  String url="jdbc:mysql://localhost:3307/javaadvance";
   	   String user="root";
   	   String pwd="MyNewPass@123";
   	  Connection conn=DriverManager.getConnection(url, user, pwd);
   	    Statement stmt=conn.createStatement();
   	   boolean res=stmt.execute("create table employeecrud(empid int primary key auto_increment,empname varchar(100) not null, empsal int not null , empadd varchar(100) , empmail varchar(100) not null)");
   	   System.out.println("created:"+res);
	}
}
