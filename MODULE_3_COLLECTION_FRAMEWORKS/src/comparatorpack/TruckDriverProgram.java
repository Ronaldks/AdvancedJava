package comparatorpack;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Truck{
	int truckNo;
	String model;
	int capacity;
	
	public Truck(int truckNo, String model, int capacity) {
		this.truckNo = truckNo;
		this.model = model;
		this.capacity = capacity;
	}
}

class Driverr{
	String name;
	int experience;
	double salary;
	Truck truck;
	
	public Driverr(String name, int experience, double salary, Truck truck) {
		this.name = name;
		this.experience = experience;
		this.salary = salary;
		this.truck = truck;
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "name: "+name+" | Experience: "+experience+" | Salary: "+salary+" | Truck No: "+truck.truckNo+" | Truck Model: "+truck.model+" | Capacity: "+truck.capacity;
	}
	
}


public class TruckDriverProgram {

	public static void main(String[] args) {
		
		
		Truck t1=new Truck(101,"Ashok Leyland",1000);
		Truck t2=new Truck(102, "Volvo", 2000);
		Truck t3=new Truck(103, "Benz", 3000);
		
		List<Driverr> drivers=new ArrayList<Driverr>();
		drivers.add(new Driverr("Ronald", 2, 10000, t1));
		drivers.add(new Driverr("Campbel", 10, 20000, t2));
		drivers.add(new Driverr("jithu", 4, 45000, t3));
		drivers.add(new Driverr("Ajith", 2, 5000, t1));
		drivers.add(new Driverr("Pullan", 3, 50090, t3));
		drivers.add(new Driverr("Akshay", 5, 5000, t2));
		
		Driverr result=drivers.stream()
				.max(Comparator
					.comparingInt((Driverr d)->d.experience)
					.thenComparingDouble(d->-d.salary)
					.thenComparing(d->d.name,Comparator.reverseOrder()))
				
				.get();
		
		System.out.println("Driver with highest driviing experience");
		System.out.println("with low salary");
		System.out.println("and name that come alphabeticaaly first: ");

		System.out.println(result);
		
	}

}
