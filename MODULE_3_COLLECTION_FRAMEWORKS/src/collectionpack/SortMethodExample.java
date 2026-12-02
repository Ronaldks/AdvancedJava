package collectionpack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SortMethodExample {

	public static void main(String[] args) {

		List<String> list = new ArrayList<String>();
		list.add("C");
		list.add("Core Java");
		list.add("Advanced Java");

		System.out.println("Initial Collection value: " + list);
		Collections.addAll(list, "Servlet", "JSP");

		System.out.println("After adding elements collection value: " + list);

		String[] strAdd = { "C#", ".NET" };
		Collections.addAll(list, strAdd);

		System.out.println("After adding elements collection value: " + list);

		Collections.sort(list);

		System.out.println("After sorting: " + list);
	}

}
