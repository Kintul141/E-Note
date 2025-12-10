package com.enote.dao;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.enote.util.DBConnection;


public class UserValidDao 
{
	public static boolean authenticateUser(String username, String password) {
		String selectQuery="SELECT * FROM user WHERE username='"+username+"' AND password='"+password+"'";
		System.out.println("Select Query : "+selectQuery);
		
		Connection conn=DBConnection.getConnection();
		Statement stmt=null;
		
		if(conn!=null) {
			try {
				stmt =conn.createStatement();
				ResultSet rs= stmt.executeQuery(selectQuery);
				
				if(rs.next()) {
					return true;
				}else {
					return false;
				}
				
			} catch (SQLException e) {
				
				e.printStackTrace();
			}
		}else {
			System.out.println("DB not Conn.");
		}
		return false;
	}
	
}
