package crudoperations;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class Client {

	public static void main(String[] args) {
		
        String url="jdbc:mysql://localhost:3307/javaadvance";
        String user="root";
    	   String pwd="MyNewPass@123";
    	   Scanner sc = new Scanner(System.in);
    	   try {
    		   Connection conn=DriverManager.getConnection(url, user, pwd);
    		   System.out.println("connection established");
    		   while(true) {
    			   System.out.println("*\n Employee Management Application****");
    			   System.out.println("1.Add Employee");
    			   System.out.println("2.Update Employee by id");
    			   System.out.println("3.get Employee by id");
    			   System.out.println("4.Get All Employees");
    			   System.out.println("5.Delete Employee by id");
    			   System.out.println("6.Exit");
    			   System.out.println("Enter an option");
    			   int option=sc.nextInt();
    			   switch(option) {
    			   //add employeee
    			   case 1:
    				   System.out.println("\n Employee details");
    				   sc.nextLine();
    				   System.out.println("enter employee name :");
    				   String empName=sc.nextLine();
    				   System.out.println("enter employee salary:");
    				    int empSal=sc.nextInt();
    				    sc.nextLine();
    				    System.out.println("enter employee address");
    				    String empAdd=sc.nextLine();
    				    System.out.println("enter employee email");
    				    String empMail=sc.nextLine();
  String insert="insert into employeecrud(empname,empsal,empadd,empmail) values(?,?,?,?)";
  
  try(PreparedStatement psmt=conn.prepareStatement(insert ,Statement.RETURN_GENERATED_KEYS)) {
							psmt.setString(1, empName);
							psmt.setInt(2,empSal);
							psmt.setString(3, empAdd);
							psmt.setString(4, empMail);
							int row = psmt.executeUpdate();
							if(row>0) {
								ResultSet rs = psmt.getGeneratedKeys();
								if(rs.next()) {
									System.out.println("Employee inserted Successfully");
									System.out.println("Employee id:"+rs.getInt(1));
								}
								rs.close();
							}
						} 
    				    break;
    			   case 2:
    				   System.out.println("\n employee updating details");
System.out.println("enter employee id to update :");
int eid1=sc.nextInt();
sc.nextLine();
   System.out.println("enter employee name :");
   String eName=sc.nextLine();
   System.out.println("enter employee salary:");
   int eSal=sc.nextInt();
   sc.nextLine();
   System.out.println("enter employee address");
   String eAdd=sc.nextLine();
   System.out.println("enter employee email");
   String eMail=sc.nextLine();
    				 
    	String update="update employeecrud set empname=?,empsal=?,empmail=?,where empid=?";
    	try(PreparedStatement psmt=conn.prepareStatement(update)){
    		psmt.setString(1, eName);
    		psmt.setInt(2, eSal);
    		psmt.setString(3, eAdd);
    		psmt.setString(4, eMail);
    		psmt.setInt(5, eid1);
    		int rows= psmt.executeUpdate();
    		if(rows>0) {
    			System.out.println("Employee updated successfully");
    		}else {
    			System.out.println("employee not found ");
    		}
    		
    	}
    	break;
    	
     case 3:
    	 System.out.println("********get employee Details*******");
    	 System.out.println("enter employees id:");
    	 int eid2=sc.nextInt();
    	 String getemp="select * from employeecrud where empid=?";
    	 try(PreparedStatement psmt=conn.prepareStatement(getemp)){
    		 psmt.setInt(1, eid2);
    		 try(ResultSet rs=psmt.executeQuery()){
    			 if(rs.next()) {
    				 System.out.println("employee id:"+rs.getInt(1));
    				 System.out.println("employee Name:"+rs.getString(2));
    				 System.out.println("employee salary:"+rs.getInt(3));
    				 System.out.println("employee address:"+rs.getString(4));
    				 System.out.println("employee mail:"+rs.getString(5));
    			 }
    			 else {
    				 System.out.println("no employee found");
    			 }
    			 
    		 }
    	 }
    		break;
    		
     case 4:
    	 System.out.println("display all employees");
    	 String allemp="select * from employeecrud";
    	 try(PreparedStatement psmt = conn.prepareStatement(allemp))
    	 {
    		try(ResultSet rs = psmt.executeQuery()){
    			boolean found = false;
    			while(rs.next()) {
    				found= true;
    				 System.out.println("employee id:"+rs.getInt(1));
    				 System.out.println("employee Name:"+rs.getString(2));
    				 System.out.println("employee salary:"+rs.getInt(3));
    				 System.out.println("employee address:"+rs.getString(4));
    				 System.out.println("employee mail:"+rs.getString(5));
    				
    			}
    			if(!found) {
    				System.out.println("no data found");
    			}
    		}
    	 }
    		break;  
    	 
     case 5:
    	 System.out.println("enter employee id to delete:");
    	 int eid3=sc.nextInt();
    	 String deleteq="delete from employeecrud where empid=?";
    	 try(PreparedStatement psmt = conn.prepareStatement(deleteq)){
    		 psmt.setInt(1, eid3);
    		 int rows= psmt.executeUpdate();
    		 if(rows>0) {
    			 System.out.println("employee selected");
    		 }else {
    			 System.out.println("no employee found");
    		 }
    	 }
    	 break;
     case 6:
    	 conn.close();
    	 return;
    	 
    	 default:
    		 System.out.println("wrong selection");
    			   }
    		   }
    	   }
    		
    			     
		catch (Exception e) {
			
			System.out.println("database error");
			e.printStackTrace();
			
			
		}
    	  
     
    	   
	}
	

}
