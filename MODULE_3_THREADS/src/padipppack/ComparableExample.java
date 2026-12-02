package padipppack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ComparableExample {

	public static void main(String[] args) {

		List<Student> list = new ArrayList<Student>();

		list.add(new Student(101, "Ronald", 26));
		list.add(new Student(102, "jithu", 22));
		list.add(new Student(103, "campbel", 25));

		Collections.sort(list);
		for (Student s : list) {
			System.out.println(s.rollNo + " " + s.name + " " + s.age);
		}

	}

}
