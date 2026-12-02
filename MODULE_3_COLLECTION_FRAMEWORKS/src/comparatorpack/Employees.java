package comparatorpack;

import java.util.Comparator;

public class Employees {

	int age;
	String name;
	double salary;

	public Employees(int age, String name, double salary) {
		super();
		this.age = age;
		this.name = name;
		this.salary = salary;
	}
}

class AgeComparator implements Comparator<Employees> {

	@Override
	public int compare(Employees e1, Employees e2) {
		return Integer.compare(e1.age, e2.age);
	}
}

class NameComparator implements Comparator<Employees> {

	@Override
	public int compare(Employees e1, Employees e2) {

		return e1.name.compareTo(e2.name);
	}
}
