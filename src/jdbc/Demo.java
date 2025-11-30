package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {
		
		String url = "jdbc:mysql://localhost:3306/employee";
		String un = "root";
		String pwd = "Prajwal@2221";
		Connection con = null;
		//PreparedStatement pstmt = null;
		Statement stmt = null;
		ResultSet res = null; 	
		
		try 
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver loaded successfully");
			
			con = DriverManager.getConnection(url, un, pwd);
			System.out.println("Connection establish");
			
			String query = "delete from emp where name= 'rob'";
			
			stmt = con.createStatement();
			
			System.out.println("Number of rows deleted: " + stmt.executeUpdate(query));
			
			
			
			
			
			
			
			
			
		}		
		
		catch (ClassNotFoundException e)
		{
			System.out.println("Driver not loaded successfully");
		}
		catch (SQLException e)
		{
			System.out.println("Connection not estibalish");
			e.printStackTrace();
		}
		
		try {
			stmt.close();
			con.close();
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
	}

}
