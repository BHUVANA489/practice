package connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Account {

	public static void main(String[] args) throws SQLException {
		String url="jdbc:mysql://localhost:3307/javaadvance";
		   String user="root";
		   String pwd="MyNewPass@123";
		   try {
			   Connection conn=DriverManager.getConnection(url, user, pwd);
			   System.out.println("connection established");
	             conn.setAutoCommit(false);
			//start transactions
	             try {
					String deductQuery ="update account_table set amount=amount-? where acc_id =? and amount>=?";
					 PreparedStatement ps1=conn.prepareStatement(deductQuery);
					 ps1.setDouble(1, 2000);
					 ps1.setInt(2, 101);
					 ps1.setDouble(3,2000);
					 int deductRows=ps1.executeUpdate();
					 if(deductRows!=1) {
						throw new SQLException("debit  failed"); 
					 }
					 System.out.println("credited to suresh accout:2000");
					 conn.commit();
				} catch (Exception e) {
					// TODO: handle exception
					conn.rollback();
					System.out.println("faild the transaction");
					System.out.println("all transaction rollbacked");
					System.out.println("reason:"+e.getMessage());
				}
	             
	            conn.close(); 
	             
		} catch (SQLException e) {
			// TODO: handle exception
		       e.printStackTrace();
		}
		 

	}

}
