package com.controller;

import java.io.IOException;

import com.employeedao.EmployeeDAO;
import com.employeedto.LoginEmp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
//	private static final long serialVersionUID = 1L;
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		int empid = Integer.parseInt(request.getParameter("empid"));
		String password = request.getParameter("password");
		LoginEmp l = new LoginEmp();
		l.setEmpid(empid);
		l.setPassword(password);
		EmployeeDAO e = new EmployeeDAO();
		String status = e.selectEmployee(l);
		if (status.equals("success")) {
			HttpSession session = request.getSession();
			session.setAttribute("empid", empid);
//			request.setAttribute("empid", empid);
			RequestDispatcher rd = request.getRequestDispatcher("home.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
			rd.forward(request, response);
		}
	}

}
