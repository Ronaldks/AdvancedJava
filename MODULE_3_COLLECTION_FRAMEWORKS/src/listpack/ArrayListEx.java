package listpack;
import java.util.ArrayList;
import java.util.List;

public class ArrayListEx {

	public static void main(String[] args) {
		
		ArrayList<String> names=new ArrayList<String>();
		
		names.add("Ronald");
		names.add("campbel");
		names.add("Jithu");
		//names.add(1);
		
		List<String> name=new ArrayList<String>();
		name.add("kiran");
		name.add("boney");
		name.add("jeeva");
		
		names.addAll(name);
		System.out.println(names);
		
		System.out.println(names.contains("ronald"));
		
		names.remove(3);
		System.out.println(names);
		
		System.out.println(names.get(3)); 
		

		
	}

}
