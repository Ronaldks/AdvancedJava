package padipppack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CompEmp {

	public static void main(String[] args) {

		List<EmployeeComp> emps = new ArrayList<EmployeeComp>();

		emps.add(new EmployeeComp(114, "Devu", 25));
		emps.add(new EmployeeComp(105, "Bini", 26));
		emps.add(new EmployeeComp(107, "kripz", 24));

		System.out.println(emps);

		Collections.sort(emps,new EmployeeComp.nameComparator());
		System.out.println("Sorting by name");

		for (EmployeeComp e : emps) {
			System.out.println(e);
		}
		Collections.sort(emps, new EmployeeComp.AgeComparator());

		System.out.println("Sorting by age");
		for (EmployeeComp e : emps) {
			System.out.println(e);
		}

	}

}
