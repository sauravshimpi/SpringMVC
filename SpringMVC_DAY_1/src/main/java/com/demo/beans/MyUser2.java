package com.demo.beans;


public class MyUser2 {

	private String Uname;
	private String role;
	public MyUser2() {
		super();
	}
	public MyUser2(String uname, String role) {
		super();
		Uname = uname;
		this.role = role;
	}
	public String getUname() {
		return Uname;
	}
	public void setUname(String uname) {
		Uname = uname;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	@Override
	public String toString() {
		return "MyUser2 [Uname=" + Uname + ", role=" + role + "]";
	}
}