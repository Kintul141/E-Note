package com.enote.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.royal.util.DBConnection;

public class DBConnection {
	
	
	private static final String USERNAME="root";
	private static final String PASSWORD="kintul@0203@shah";
	private static final String URLNAME="jdbc:mysql://localhost:3306/enote";
	private static final String DRIVERCLASS="com.mysql.cj.jdbc.Driver";
	
	public static Connection getConnection() {
		Connection conn=null;
		
		try {
			Class.forName(DRIVERCLASS);
			conn=DriverManager.getConnection(URLNAME, USERNAME, PASSWORD);
			
			if(conn!=null) {
				System.out.println("DB Connected:) : "+conn);
			}
			else {
				System.out.println("DB Not Connected :): "+conn);
			}
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return conn;
	}
	public static void main(String[] args) {
		Connection conn=DBConnection.getConnection();
		System.out.println("conn : "+conn);
	}
}
