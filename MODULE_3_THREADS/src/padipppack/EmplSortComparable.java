package padipppack;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class EmplSortComparable {

	public static void main(String[] args) {

		List<Employeeee> empp = new ArrayList<Employeeee>();

		empp.add(new Employeeee(200, "jithu", 111));
		empp.add(new Employeeee(101, "campbel", 121));
		empp.add(new Employeeee(234, "ronald", 1));
		empp.add(new Employeeee(265, "alan", 11331));
		
		System.out.println("Before sorting");
		System.out.println(empp);
		
		Collections.sort(empp);
		System.out.println("After sorting");
		System.out.println(empp);
	}

}
