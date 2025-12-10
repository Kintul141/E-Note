package com.enote.controller;

import java.io.IOException;
import java.io.PrintWriter;

import com.enote.bean.Userbean;
import com.enote.dao.UserDao;
import com.enote.util.StringUtil;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class RegisterServlet extends HttpServlet 
{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String username= req.getParameter("username");
		String password=req.getParameter("password");
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String phone=req.getParameter("phone");
		boolean flag=false;
		Userbean ubean=new Userbean();
		if(!StringUtil.isValid(username)) {
			flag = true;
			req.setAttribute("usernameErr","<font color = 'red'>Please enter valid UsrName.</font>");
		}else {
			ubean.setUsername(username);
		}
		
		if(!StringUtil.isValid(password)) {
			flag = true;
			req.setAttribute("passwordErr","<font color = 'red'>Please enter valid Password.</font>");
		}else {
			ubean.setPassword(password);
		}
		if(!StringUtil.isValid(name)) {
			flag = true;
			req.setAttribute("nameErr","<font color = 'red'>Please enter valid Password.</font>");
		}
		if(!StringUtil.isValid(email)) {
			flag = true;
			req.setAttribute("emailErr","<font color = 'red'>Please enter valid Password.</font>");
		}
		if(!StringUtil.isValid(phone)) {
			flag = true;
			req.setAttribute("phoneErr","<font color = 'red'>Please enter valid Password.</font>");
		}
		
		RequestDispatcher rd=null;
		req.setAttribute("ubean",ubean);
		if(flag) {
			rd=req.getRequestDispatcher("Register.jsp");
		}else {
			UserDao udao=new UserDao();
			int rawAffect = udao.insertUser(ubean);
			if(rawAffect>0) {
				rd=req.getRequestDispatcher("Login.jsp");
			}else {
				req.setAttribute("dbErr", "<font color='red'> Check your Database Server</font>");
				rd = req.getRequestDispatcher("Register.jsp");
			}
		}
		
		rd.forward(req, resp);
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
}
