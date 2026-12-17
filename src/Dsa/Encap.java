package Dsa;
import java.util.*;
class Student{
	private int id;
	private String name;
	Student(){
		
	}
	public Student(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + "]";
	}
	
	
}

public class Encap {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int id = scan.nextInt();
		scan.nextLine();
		String name = scan.nextLine();
		Student s = new Student(id,name);
		System.out.print(s);
		
	}

}
