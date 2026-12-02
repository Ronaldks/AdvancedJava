package comparatorpack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Company {
	String name;

	Company(String name) {
		this.name = name;
	}
}

class Developer {
	String name;
	int experience;
	double salary;
	Company company;

	public Developer(String name, int experience, double salary, Company company) {
		this.name = name;
		this.experience = experience;
		this.salary = salary;
		this.company = company;
	}

	@Override
	public String toString() {
		return "Name: " + name + "| Experience: " + experience + "| Salary: " + salary + "| Company: " + company;
	}
}

public class TwoClass {

	public static void main(String[] args) {

		Company c1 = new Company("Google");
		Company c2 = new Company("MIcrosoft");
		Company c3 = new Company("Amazon");

		List<Developer> developers = new ArrayList<Developer>();

		developers.add(new Developer("Ronald", 3, 30000, c1));
		developers.add(new Developer("Campbel", 3, 35000, c1));
		developers.add(new Developer("Jithu", 2, 40000, c1));

		developers.add(new Developer("Pullan", 4, 45000, c2));
		developers.add(new Developer("Ajith", 3, 42000, c2));

		developers.add(new Developer("david", 1, 25000, c3));
		developers.add(new Developer("asha", 5, 50000, c3));
		
		
		Developer result= developers.stream()
				.max(Comparator.comparingInt((Developer d)->d.experience)
						.thenComparing(d->d.salary,Comparator.reverseOrder()))
							.orElse(null);
		
		System.out.println("Developer with highest experience");
		System.out.println("and lowest salary");
		System.out.println(result);

	}

}
