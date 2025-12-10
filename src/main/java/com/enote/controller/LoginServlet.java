package com.enote.controller;

import java.io.IOException;



import com.enote.dao.UserValidDao;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/Login")
public class LoginServlet extends HttpServlet 
{
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		RequestDispatcher rd =null;
		HttpSession session = null;
		if(UserValidDao.authenticateUser(username.trim(),password.trim())) {
				rd=request.getRequestDispatcher("Home.jsp");
				session=request.getSession();
				session.setAttribute("username", username);
			}else {
				request.setAttribute("loginCedErr", "<font color = 'red'>Login Credential Invalid \n\t Please Enter Valid Parameters</font>");
				rd=request.getRequestDispatcher("Login.jsp");
			}
		
		rd.forward(request, response); 
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
}
