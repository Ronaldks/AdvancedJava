package comparablepack;
import java.util.*;
import java.io.*;



public class TestComparable {

	public static void main(String[] args) {
		
		ArrayList<Student> a1=new ArrayList<Student>();
		
		a1.add(new Student(101, "Ronald",22));
		a1.add(new Student(102,"Campbel",23));
		a1.add(new Student(103,"Jithu",21));
		
		Collections.sort(a1);
		
		for(Student st:a1) {
			//System.out.println(st.rollNo+" "+st.name+" "+st.age);
			System.out.println(st);
		}
		
	}

}
