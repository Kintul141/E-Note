package com.enote.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.enote.bean.Userbean;
import com.enote.util.DBConnection;

public class UserDao {
	public int insertUser(Userbean ubean) {
		int RawAffected=0;
		String insertQuery="INSERT INTO user (username,password) VALUES(?,?)";
		Connection conn=DBConnection.getConnection();
		PreparedStatement pstm=null;
		
		if(conn!=null) {
			
			try {
				pstm=conn.prepareStatement(insertQuery);
				pstm.setString(1,ubean.getUsername());
				pstm.setString(2,ubean.getPassword());
				
				RawAffected=pstm.executeUpdate();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
			
			
		}else {
			System.out.println("DB not Connected:>");
		}
		return RawAffected;
	}
}
