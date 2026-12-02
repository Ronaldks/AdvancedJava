package comparablepack;

 class Employees implements Comparable<Employees> {

	public int id;
	 public String name;
	 public double salary;
	 
	 public Employees(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public int compareTo(Employees e) {
		
		if(this.id==e.id) {
			return 0;
		}
		else if(this.id>e.id) {
			return 1;
		}
		else {
			return -1;
		}
	}
	 
//	 @Override   //use this method when not using the generic
//	public int compareTo(Object o) {
//		 int value=0;
//		 Employees emp=(Employees)o;
//		 if(this.id>emp.id) {
//			 value=1;
//		 }
//		 else if(this.id<emp.id) {
//			 value=-1;
//		 }
//		 else {
//			 value=0;
//		 }
//		 
//		 return value;
//	}
//	
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return "ID: "+id+" Name: "+name+" Salary: "+salary;
	}

}
