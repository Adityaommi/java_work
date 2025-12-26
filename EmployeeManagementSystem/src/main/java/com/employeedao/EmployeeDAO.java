package com.employeedao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.employeedto.DeleteEmp;
import com.employeedto.Employee;
import com.employeedto.LoginEmp;
import com.utility.ConnectionClass;
public class EmployeeDAO implements DAOInterface{
	Connection con;
	String status="fail";

	@Override
	public String insertEmployee(Employee e) {
		try {
			con=ConnectionClass.getConnection();
			PreparedStatement pst=con.prepareStatement("insert into employee values(?,?,?,?)");
			pst.setInt(1, e.getEmpid());
			pst.setString(2, e.getFullname());
			pst.setString(3, e.getPassword());
			pst.setString(4, e.getEmail());
			
			int n=pst.executeUpdate();
			if(n>0) {
				status="success";
			}
		}catch(Exception e1) {
			e1.printStackTrace();
		}
		return status;
	}

	@Override
	public String selectEmployee(LoginEmp l) {
		try {
			con=ConnectionClass.getConnection();
			PreparedStatement pst=con.prepareStatement("select * from employee where empid=? and pwd=?");
			pst.setInt(1, l.getEmpid());
			pst.setString(2, l.getPassword());
			ResultSet rs=pst.executeQuery();
			int count=0;
			while(rs.next()) {
				count++;
			}
			if(count>0) {
				status="success";
			}
		}catch(Exception e1) {
			e1.printStackTrace();
		}
		return status;
	}

	@Override
	public String updateEmployee(Employee e) {
		try {
			con=ConnectionClass.getConnection();
			PreparedStatement pst=con.prepareStatement("update employee set fullname=?,pwd=?,email=? where empid=?");
			pst.setString(1, e.getFullname());
			pst.setString(2, e.getPassword());
			pst.setString(3, e.getEmail());
			pst.setInt(4, e.getEmpid());
			
			int n=pst.executeUpdate();
			if(n>0) {
				status="success";
			}
		}catch(Exception e1) {
			e1.printStackTrace();
		}
		return status;
	}

	@Override
	public String deleteEmployee(DeleteEmp d) {
		try {
			con=ConnectionClass.getConnection();
			PreparedStatement pst=con.prepareStatement("delete from employee where empid=?");
			pst.setInt(1, d.getEmpid());
			int n=pst.executeUpdate();
			if(n>0) {
				status="success";
			}
		}catch(Exception e1) {
			e1.printStackTrace();
		}
		return status;
	}

	@Override
	public List<Employee> getAllEmployees() {
		List<Employee> li=new ArrayList<Employee>();
		try {
			con=ConnectionClass.getConnection();
			PreparedStatement pst=con.prepareStatement("select * from employee");
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				Employee e=new Employee();
				e.setEmpid(rs.getInt(1));
				e.setFullname(rs.getString(2));
				e.setEmail(rs.getString(4));
				li.add(e);
			}
		}catch(Exception e1) {
			e1.printStackTrace();
		}
		return li;
	}
}
