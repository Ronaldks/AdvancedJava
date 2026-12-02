package serializationpack;

import java.io.Serializable;

public class Employee implements Serializable {
	
	int id;
	String name;
	double salary;
	
	public Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	private static final long serialVersionUID = 1L;

	public void display() {
		System.out.println("ID: "+id);
		System.out.println("Name: "+name);
		System.out.println("Salary: "+salary);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
