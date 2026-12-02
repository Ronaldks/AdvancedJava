package comparablepack;
import java.util.*;
public class EmployeeSortingComparable {

	public static void main(String[] args) {
		
		ArrayList<Employees> al=new ArrayList<Employees>();
		
		al.add(new Employees(201, "Ronald", 10000));
		al.add(new Employees(101, "campbel", 10002));
		al.add(new Employees(100, "Jithu", 10001));
		
		Collections.sort(al);
		
		for(Employees e: al) {
			System.out.println(e);
		}
		
	}

}
