package com.controller;

import java.io.IOException;

import com.employeedao.EmployeeDAO;
import com.employeedto.Employee;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/EmployeeController")
public class EmployeeController extends HttpServlet {
//	private static final long serialVersionUID = 1L;
	public EmployeeController() {
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int empid=Integer.parseInt(request.getParameter("empid"));
		String fullname=request.getParameter("fullname");
		String password=request.getParameter("password");
		String email=request.getParameter("email");
		
		Employee e=new Employee();
		e.setEmpid(empid);
		e.setFullname(fullname);
		e.setPassword(password);
		e.setEmail(email);
		
		EmployeeDAO e1=new EmployeeDAO();
		String status=e1.insertEmployee(e);
		if(status.equals("success")) {
		RequestDispatcher rd=request.getRequestDispatcher("login.jsp");
		rd.forward(request, response);
		}else {
			RequestDispatcher rd=request.getRequestDispatcher("index.jsp");
			rd.forward(request, response);
		}
	}

}
