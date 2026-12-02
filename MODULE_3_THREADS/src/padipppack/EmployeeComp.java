package padipppack;

import java.util.Comparator;

public class EmployeeComp {

	int empNo;
	String name;
	int age;

	EmployeeComp(int empNo, String name, int age) {
		this.empNo = empNo;
		this.name = name;
		this.age = age;
	}

	static class AgeComparator implements Comparator<EmployeeComp> {

		@Override
		public int compare(EmployeeComp e1, EmployeeComp e2) {

			if (e1.age == e2.age) {
				return 0;
			} else if (e1.age > e2.age) {
				return 1;
			} else {
				return -1;
			}
		}

	}
	
	static class nameComparator implements Comparator<EmployeeComp>{

		@Override
		public int compare(EmployeeComp e1, EmployeeComp e2) {
			
			return e1.name.compareTo(e2.name);
		}
		
	}
	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "EmpNo: "+empNo+" "+"EmpName: "+name+" "+"age: "+age;
	}

}
