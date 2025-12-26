package com.employeedto;

public class Employee {
	private int empid;
	private String fullname;
	private String password;
	private String email;
	public Employee() {
		
	}
	public Employee(int empid, String fullname, String password, String email) {
		this.empid=empid;
		this.fullname = fullname;
		this.password = password;
		this.email=email;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getFullname() {
		return fullname;
	}
	public void setFullname(String fullname) {
		this.fullname = fullname;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Employee [empid=" + empid + ", fullname=" + ", email=" + email
				+ "]";
	}
	
	
}
