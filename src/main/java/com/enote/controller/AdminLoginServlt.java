package com.enote.controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/adminLogin")
public class AdminLoginServlt extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String adminusername = request.getParameter("adminusername");
		String adminpassword = request.getParameter("adminpassword");
		RequestDispatcher rd =null;
		HttpSession session = null;
		if((adminusername.trim().equals("kintul_shah")) && (adminpassword.trim().equals("k123")) ){
				rd=request.getRequestDispatcher("Admin.jsp");
				session=request.getSession();
				session.setAttribute("adminusername", adminusername);
			}else {
				request.setAttribute("AdminloginCedErr", "<font color='red'>Admin-Login Credential Invalid \n\t Please Enter Valid Parameters</font>");
				rd=request.getRequestDispatcher("AdminLogin.jsp");
			}
		
		rd.forward(request, response); 
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
}
