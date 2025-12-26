package com.employeedto;

public class LoginEmp {
	private int empid;
	private String password;
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "LoginEmp [empid=" + empid+"]";
	}
	public LoginEmp(int empid, String password) {
		super();
		this.empid = empid;
		this.password = password;
	}
	public LoginEmp() {};
}
