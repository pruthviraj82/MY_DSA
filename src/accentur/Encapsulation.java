package accentur;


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
		Scanner scan = new Scanner(System.in);
		
		int n = scan.nextInt();
		scan.nextLine();
		Employee[]  e1 =  new Employee[n];
		
		for(int i = 0; i<n;i++) {
			String s = scan.nextLine();
			String[] st = s.split(",");
			int a = Integer.parseInt(st[0]);
			e1[i] = new Employee(a,st[1],st[2]);
			
			
		}
		for(int i =0; i<e1.length;i++) {
			System.out.print(e1[i]+" ");
			
		}
		
	}

}
