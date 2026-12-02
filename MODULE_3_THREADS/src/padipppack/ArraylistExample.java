package padipppack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArraylistExample {

	public static void main(String[] args) {
		
		List<String>courses=new ArrayList<String>();
		courses.add("java");
		courses.add("Spring");
		courses.add("Springboot");
		
		Iterator<String> iter=courses.iterator();
		
		while(iter.hasNext()) {
			if(iter.next().equals("Spring")) {
				iter.remove();
			}
		}
		System.out.println(courses);
	}

}
