package padipppack;

public class Employeeee implements Comparable<Employeeee> {

	public int id;
	public String name;
	public double salary;

	public Employeeee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
	
	
	@Override
	public String toString() {
		return this.id+" "+this.name+" "+this.salary;
	}


	@Override
	public int compareTo(Employeeee o) {
		int value=0;
		// TODO Auto-generated method stub
		if(this.id>o.id) {
			value=1;
		}
		else if(this.id<o.id) {
			value=-1;
		}
		else {
			value=0;
		}
		return value;
	}

}
