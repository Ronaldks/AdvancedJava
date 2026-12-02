package comparatorpack;

import java.util.*;

public class ComparatorDemo {

	public static void main(String[] args) {

		ArrayList<Employees> list = new ArrayList<Employees>();

		list.add(new Employees(21, "Ronald", 20000));
		list.add(new Employees(20, "Jithu", 10001));
		list.add(new Employees(19, "Campbel", 29999));

		for(Employees e:list) {
			System.out.println("Age: "+e.age+" Name: "+e.name+" Salary: "+e.salary);

		}

		System.out.println("==========================");

		System.out.println("=====Sorting by Age======");

		Collections.sort(list, new AgeComparator());

		for (Employees e : list) {
			System.out.println("Age: " + e.age + " Name: " + e.name + " Salary: " + e.salary);
		}

		System.out.println("================");

		System.out.println("=======Sorting by name=======");

		Collections.sort(list, new NameComparator());

		for (Employees e : list) {
			System.out.println("Age: " + e.age + " Name: " + e.name + " Salary: " + e.salary);
		}

	}

}
