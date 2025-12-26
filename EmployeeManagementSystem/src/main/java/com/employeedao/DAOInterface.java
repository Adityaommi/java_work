package com.employeedao;

import java.util.List;

import com.employeedto.DeleteEmp;
import com.employeedto.Employee;
import com.employeedto.LoginEmp;

public interface DAOInterface {
	String insertEmployee(Employee e);
	String selectEmployee(LoginEmp l);
	String updateEmployee(Employee e);
	String deleteEmployee(DeleteEmp d);
	List<Employee> getAllEmployees();
 }
