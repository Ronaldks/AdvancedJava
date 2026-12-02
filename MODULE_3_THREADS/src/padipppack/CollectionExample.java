package padipppack;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionExample {

	public static void main(String[] args) {
		
		List<String>lst=new ArrayList<String>();
		lst.add("c");
		lst.add("java");
		lst.add("python");
		
		System.out.println("initial Collection value: "+lst);
		
		Collections.addAll(lst,"servlet","jsp");
		System.out.println("After adding elements: "+lst);
		String[] strArr= {"ccc","hhh"};
		Collections.addAll(lst,strArr);
		System.out.println("After adding elements: "+lst);
		Collections.sort(lst);
		System.out.println("After sort: "+lst);

		
	}

}
