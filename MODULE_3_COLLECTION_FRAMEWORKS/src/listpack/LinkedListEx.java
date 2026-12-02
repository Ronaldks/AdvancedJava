package listpack;
import java.util.LinkedList;
public class LinkedListEx {

	public static void main(String[] args) {
		
		LinkedList<String> names =new LinkedList<String>(); 
		
		names.add("ronald");
		names.add("jithu");
		names.add("campbel");
		
		names.addFirst("pullan");
		names.add("ajith");
		names.add(2, "jeeva");
		
		System.out.println(names);
		
		
	}

}
