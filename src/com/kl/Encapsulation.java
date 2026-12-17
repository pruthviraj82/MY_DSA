package com.kl;
import java.util.*;

class Employee{
	private int id;
	private String Name;
	private String email;
	public Employee(int id, String name, String email) {
		super();
		this.id = id;
		Name = name;
		this.email = email;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", Name=" + Name + ", email=" + email + "]";
	}
	
}

public class Encapsulation {
	public static void main(String[] args) {
		
	}

}
