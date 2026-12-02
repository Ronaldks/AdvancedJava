package comparatorpack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Driver{
	int id;
	String name;
	double salary;
	int experience;
	
	public Driver(int id, String name, double salary, int experience) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.experience = experience;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "Id: "+id+" Name: "+name+" Salary: "+salary+" Experience: "+experience;
	}
}

public class DriverComparator {

	public static void main(String[] args) {
		
		List<Driver> list=new ArrayList<Driver>();
		list.add(new Driver(101, "jithu", 20000, 1));
		list.add(new Driver(102, "Campbel", 30000, 3));
		list.add(new Driver(103, "Ronald", 35000, 6));
		list.add(new Driver(103, "Ronaldo", 5000, 6));

		
		list.sort(Comparator.comparing((Driverr d)->d.experience).reversed()
				
					.thenComparingDouble(d->d.salary));
		
		System.out.println(list.get(0));
		
		

	}

}
