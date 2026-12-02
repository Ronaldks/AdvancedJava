package comparablepack;

class Student implements Comparable<Student>{

	int rollNo;
	String name;
	int age;
	
	public Student(int rollNo, String name, int age) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
	}

//	@Override
//	public int compareTo(Student st) {
//	
//		return Integer.compare(this.age,st.age);
	
	
//	}
	
	@Override
	public int compareTo(Student st) {
		
		return this.name.compareTo(st.name);
	}
	
	@Override
	public String toString() {
		
		return "RollNo: "+rollNo+" Name: "+name+" age: "+age;
	}



//	@Override
//	public int compareTo(Student st) {
//		if(age==st.age) {
//			return 0;
//		}
//		else if(age>st.age) {
//			return 1;
//		}
//		else {
//			return -1;
//		}
//		
//	}
}
